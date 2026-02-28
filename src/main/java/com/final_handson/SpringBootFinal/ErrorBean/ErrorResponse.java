package com.final_handson.SpringBootFinal.ErrorBean;

import org.springframework.http.HttpStatus;

public class ErrorResponse {
    String msg;
    HttpStatus httpStatus;
    Long timemil;

    public ErrorResponse(String msg, HttpStatus httpStatus, Long timemil) {
        this.msg = msg;
        this.httpStatus = httpStatus;
        this.timemil = timemil;
    }

    public ErrorResponse(String msg, HttpStatus httpStatus) {
        this.msg = msg;
        this.httpStatus = httpStatus;
    }


    public ErrorResponse() {

    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public Long getTimemil() {
        return timemil;
    }

    public void setTimemil(Long timemil) {
        this.timemil = timemil;
    }
}
