package com.marketplace.marketrestapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleNotFoundException (UserNotFoundException userNotFoundException){
        final var problemDetail= ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problemDetail.setDetail(userNotFoundException.getMessage());
        return new ResponseEntity<>(problemDetail,HttpStatus.NOT_FOUND);
    }

    //todo treb de facut exceptie pentru stergerea userului care nu este
}
