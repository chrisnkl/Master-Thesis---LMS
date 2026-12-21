package com.chrisnkl.lmscourseservice.domain.exception.blob;

import com.chrisnkl.lmscourseservice.domain.exception.BackendException;

public class StorageException extends BackendException {
    public StorageException(String message, Throwable e) {
        super(message, e);
    }

    public StorageException(String message) {
        super(message);
    }
}
