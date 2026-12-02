package com.chrisnkl.lmscourseservice.application.port.out;

import com.chrisnkl.lmscourseservice.domain.exception.blob.FailedDownloadBlobException;
import com.chrisnkl.lmscourseservice.domain.exception.blob.FailedUploadBlobException;

import java.time.Duration;

public interface FileStoragePort {

    String generateUploadUrl(String blobKey, String contentType, Duration ttl) throws FailedUploadBlobException;
    String generateDownloadUrl(String blobKey, String originalFileName, Duration ttl) throws FailedDownloadBlobException;
    boolean exists(String blobKey);
    void delete(String blobKey);

}
