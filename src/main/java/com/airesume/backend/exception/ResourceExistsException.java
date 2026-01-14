package com.airesume.backend.exception;

public class ResourceExistsException extends RuntimeException{

    public  ResourceExistsException(String message){
        super(message);
    }
}
