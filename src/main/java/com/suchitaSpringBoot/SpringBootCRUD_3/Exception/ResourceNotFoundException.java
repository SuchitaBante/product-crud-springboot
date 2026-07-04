package com.suchitaSpringBoot.SpringBootCRUD_3.Exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){
        super(message);
    }
}
