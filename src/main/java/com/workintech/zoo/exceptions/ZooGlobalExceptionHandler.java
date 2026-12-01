package com.workintech.zoo.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@Slf4j
@RestControllerAdvice
public class ZooGlobalExceptionHandler {

    @ExceptionHandler(ZooException.class)
    public ResponseEntity<ZooErrorResponse> handleZooException(ZooException zooException){
        log.error("Zoo exception occurred",zooException);
        String message = zooException.getMessage();
        HttpStatus httpStatus = zooException.getHttpStatus();
        long timestamp =System.currentTimeMillis();
        ZooErrorResponse zooErrorResponse = new ZooErrorResponse(httpStatus.value(),message,timestamp);
        return new ResponseEntity<>(zooErrorResponse,httpStatus);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ZooErrorResponse> handleException(Exception exception){
        log.error("Unexpected exception occurred",exception);
        String message = exception.getMessage();
        HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        long timestamp = System.currentTimeMillis();
        ZooErrorResponse zooErrorResponse = new ZooErrorResponse(httpStatus.value(),message,timestamp);
        return new ResponseEntity<>(zooErrorResponse,httpStatus);
    }
}

