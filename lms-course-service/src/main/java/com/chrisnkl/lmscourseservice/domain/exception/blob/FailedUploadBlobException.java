package com.chrisnkl.lmscourseservice.domain.exception.blob;

public class FailedUploadBlobException extends StorageException {
    public FailedUploadBlobException(String message, Throwable e) {
        super(message, e);
    }

    public FailedUploadBlobException(String message) {
        super(message);
    }
}
