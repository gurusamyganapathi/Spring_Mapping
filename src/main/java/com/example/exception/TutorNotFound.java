package com.example.exception;

public class TutorNotFound extends RuntimeException{

    public TutorNotFound(Long tutorId){
        super("Tutor is not found with this ID: "+tutorId);
    }
}
