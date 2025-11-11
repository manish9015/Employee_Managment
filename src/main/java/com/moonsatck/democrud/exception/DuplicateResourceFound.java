package com.moonsatck.democrud.exception;

public class DuplicateResourceFound extends RuntimeException{
    public  DuplicateResourceFound(String msg)
    {
        super(msg);
    }
}
