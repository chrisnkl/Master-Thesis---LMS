package com.chrisnkl.lmscourseservice.domain.exception.blob;

public class FailedDownloadBlobException extends StorageException {
    public FailedDownloadBlobException(String message, Throwable e) {
        super(message, e);
    }

    public FailedDownloadBlobException(String message) {
        super(message);
    }
}
