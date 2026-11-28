package com.maxcoolsoft.bookme.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
public class ArithmeticException extends RuntimeException {
    public ArithmeticException(String message){
        super(message);
    }
}
