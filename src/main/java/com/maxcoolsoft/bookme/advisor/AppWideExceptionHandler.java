package com.maxcoolsoft.bookme.advisor;

import com.maxcoolsoft.bookme.exception.NotFoundException;
import com.maxcoolsoft.bookme.util.response.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppWideExceptionHandler {
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<StandardResponse> handleNotFoundException(NotFoundException e){
        return new ResponseEntity<StandardResponse>(
                new StandardResponse(404,"Not Found", e.getMessage()),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<StandardResponse> handleNotFoundException(ArithmeticException e){
        return new ResponseEntity<StandardResponse>(
                new StandardResponse(500,"Arithmetic Exception", e.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
