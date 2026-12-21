package com.chrisnkl.lmscourseservice.infrastructure.storage;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.models.UserDelegationKey;
import com.azure.storage.blob.sas.BlobServiceSasSignatureValues;
import com.chrisnkl.lmscourseservice.application.port.out.FileStoragePort;
import com.chrisnkl.lmscourseservice.domain.exception.blob.StorageException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.OffsetDateTime;

@Component
@Slf4j
public class AzureStorageAdapter implements FileStoragePort {

    private static final String PREFIX = "[AzureStorageAdapter] ";
    private static final Duration CLOCK_SKEW = Duration.ofMinutes(5);
    private static final Duration DELEGATION_KEY_TTL = Duration.ofHours(1);
    private static final Duration DELEGATION_KEY_REFRESH_BUFFER = Duration.ofMinutes(10);

    private final BlobServiceClient blobServiceClient;
    private final BlobContainerClient blobContainerClient;
    private final boolean isLocalProfile;

    private volatile UserDelegationKey cachedDelegationKey;

    public AzureStorageAdapter(BlobServiceClient blobServiceClient, @Value("${azure.blob.container.course}") String blobCourseContainerName, Environment environment) {

        if (blobCourseContainerName == null || blobCourseContainerName.isBlank()) throw new StorageException("Invalid 'azure.blob.container.course' parameter.");

        this.blobServiceClient = blobServiceClient;
        this.isLocalProfile = environment.acceptsProfiles(Profiles.of("local"));
        blobContainerClient = blobServiceClient.getBlobContainerClient(blobCourseContainerName);

        if (blobContainerClient.createIfNotExists()) log.info("[AzureStorageAdapter] Created blob container {} as it did not exist.", blobCourseContainerName);


    }


    @Override
    public String generateUploadUrl(String blobKey, String contentType, Duration ttl) {

        try {

            BlobClient blobClient = blobContainerClient.getBlobClient(blobKey);


        } catch (Exception e) {

        }
        return "";
    }

    @Override
    public String generateDownloadUrl(String blobKey, String originalFileName, Duration ttl) {
        return "";
    }

    @Override
    public boolean exists(String blobKey) {
        if (blobKey == null || blobKey.isBlank()) return false;

        try {
            return blobContainerClient.getBlobClient(blobKey).exists();
        } catch (Exception e) {
            log.error(PREFIX + "Failed to check existence for blobKey='{}'", blobKey, e);
            throw new StorageException("Failed to check file existence.", e);
        }
    }

    @Override
    public void delete(String blobKey) {
        if (blobKey == null || blobKey.isBlank()) return;
        try {
            blobContainerClient.getBlobClient(blobKey).deleteIfExists();
        } catch (Exception e) {
            log.error(PREFIX + "Failed to delete blobKey='{}'", blobKey, e);
            throw new StorageException("Failed to delete file.", e);
        }
    }

    private String signSas(BlobClient blobClient, BlobServiceSasSignatureValues values) {
        if (isLocalProfile) return blobClient.generateSas(values);
        return blobClient.generateUserDelegationSas(values, getOrRefreshDelegationKey());
    }

    private UserDelegationKey getOrRefreshDelegationKey() {
        UserDelegationKey key = this.cachedDelegationKey;
        OffsetDateTime refreshThreshold = OffsetDateTime.now().plus(DELEGATION_KEY_REFRESH_BUFFER);

        if (key != null && key.getSignedExpiry().isAfter(refreshThreshold)) return key;

        synchronized (this) {
            key = this.cachedDelegationKey;
            if (key == null || !key.getSignedExpiry().isAfter(refreshThreshold)) {
                OffsetDateTime now = OffsetDateTime.now();
                key = blobServiceClient.getUserDelegationKey(now.minus(CLOCK_SKEW), now.plus(DELEGATION_KEY_TTL));
                this.cachedDelegationKey = key;
            }
            return key;
        }
    }

    private void validateKeyAndTtl(String blobKey, Duration ttl) {
        if (blobKey == null || blobKey.isBlank()) {
            throw new StorageException("Invalid 'blobKey' parameter.");
        }
        if (ttl == null || ttl.isNegative() || ttl.isZero()) {
            throw new StorageException("Invalid 'ttl' parameter.");
        }
    }

}
