package com.projectmannage.springads.infrastructure.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
@ControllerAdvice
public class AppExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<Object> handleRequestExceptions(RuntimeException ex, WebRequest request) {
        return handleExceptionInternal(ex, ex.getErrorCode, new HttpHeaders(), HttpStatus.BAD_REQUEST,
                request);
    }
    @ExceptionHandler(value = Throwable.class)

    private ResponseEntity<Object> handleException(Exception ex, String errorCode, String message, HttpStatus status, WebRequest request) {
        ServletWebRequest servletWebRequest = (ServletWebRequest) request;
        return handleExceptionInternal(ex, RestError.builder().errorCode(errorCode).errorCodeMessage(message).status(String.valueOf(status.value())).path(servletWebRequest.getRequest().getRequestURI()).build(),
                new HttpHeaders(),
                HttpStatus.INTERNAL_SERVER_ERROR,
                request);
    }
//    @ExceptionHandler(value = {Exception.class})
//    public ResponseEntity<Object> handlerGenericException(Exception ex, WebRequest request) {
//        ServletWebRequest servletWebRequest = (ServletWebRequest) request;
//        return handleExceptionInternal(
//                ex,
//                new RestError(
//                        "XYZ",
//                        ex.getMessage(),
//                        HttpStatus.BAD_REQUEST.value(),
//                        servletWebRequest.getRequest().getRequestURI()
//                ),
//                new HttpHeaders(),
//                HttpStatus.BAD_REQUEST,
//                request
//        );
//    }
//
//    @ExceptionHandler(value = {RequestException.class})
//    public ResponseEntity<Object> handlerRequestException(RequestException ex, WebRequest request) {
//        ServletWebRequest servletWebRequest = (ServletWebRequest) request;
//        return handleExceptionInternal(
//                ex,
//                new RestError(
//                        "XYZ",
//                        ex.getMessage(),
//                        HttpStatus.BAD_REQUEST.value(),
//                        servletWebRequest.getRequest().getRequestURI()
//                ),
//                new HttpHeaders(),
//                HttpStatus.BAD_REQUEST,
//                request
//        );

    }
}