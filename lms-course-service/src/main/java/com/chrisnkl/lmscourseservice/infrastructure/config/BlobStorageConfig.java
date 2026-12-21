package com.chrisnkl.lmscourseservice.infrastructure.config;

import com.azure.identity.DefaultAzureCredentialBuilder;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class BlobStorageConfig {

    @Bean
    @Profile("local")
    public BlobServiceClient localBlobServiceClient(@Value("${azure.storage.endpoint}") String connectionString) {
        return new BlobServiceClientBuilder()
                .connectionString(connectionString)
                .buildClient();
    }

    @Bean
    @Profile("!local")
    public BlobServiceClient blobServiceClient(@Value("${azure.storage.endpoint}") String endpointUrl) {
            return new BlobServiceClientBuilder()
                    .endpoint(endpointUrl)
                    .credential(new DefaultAzureCredentialBuilder().build())
                    .buildClient();
    }


}
