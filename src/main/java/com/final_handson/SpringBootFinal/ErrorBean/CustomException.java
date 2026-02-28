package com.final_handson.SpringBootFinal.ErrorBean;

import org.springframework.http.HttpStatus;

public class CustomException extends RuntimeException{
    String msg;
    HttpStatus httpStatus;

    public CustomException(String msg, HttpStatus httpStatus) {
        this.msg = msg;
        this.httpStatus = httpStatus;
    }

    public CustomException(String msg) {
        this.msg = msg;
    }

    public CustomException(){

    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public String toString() {
        return "CustomException{" +
                "msg='" + msg + '\'' +
                ", httpStatus=" + httpStatus +
                '}';
    }
}
