package com.nivi.quote_api.exception;

public class QuoteNotFoundException extends RuntimeException{
    public QuoteNotFoundException(String message){
        super(message);

    }
}
