package com.final_handson.SpringBootFinal.Controller;

import com.final_handson.SpringBootFinal.ErrorBean.CustomException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import com.final_handson.SpringBootFinal.ErrorBean.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyExceptionHandler {
    @ExceptionHandler(CustomException.class)

    public ResponseEntity<ErrorResponse> handlecustomexception(CustomException e){
        ErrorResponse errorResponse = new ErrorResponse( e.getMsg() , e.getHttpStatus());
        return new ResponseEntity<>(errorResponse , HttpStatus.UNAUTHORIZED);
    }

//    public ResponseEntity<ErrorResponse> badcredentialexceptionhandling(BadCredentialsException e){
//        ErrorResponse errorResponse =  new ErrorResponse(e.getMessage() , HttpStatus.BAD_REQUEST);
//        return new ResponseEntity<>(errorResponse , HttpStatus.BAD_REQUEST);
//    }
}
