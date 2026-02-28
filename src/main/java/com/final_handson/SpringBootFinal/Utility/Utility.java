package com.final_handson.SpringBootFinal.Utility;

import org.springframework.security.core.context.SecurityContextHolder;

public class Utility {
    //all the endpoints will start with /api/public/
    public static final String PUBLIC_ENDPOINT="/api/public/**";
    public static final String JWT_TOKEN_KEYWORD="JWT";

    public String getUserFromContext(){
        return SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
    }
}
