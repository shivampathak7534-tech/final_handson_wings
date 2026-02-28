package com.final_handson.SpringBootFinal.Controller;

import com.final_handson.SpringBootFinal.ErrorBean.CustomException;
import com.final_handson.SpringBootFinal.Model.Product;
import com.final_handson.SpringBootFinal.Model.User1;
import com.final_handson.SpringBootFinal.Repo.productRepo;
import com.final_handson.SpringBootFinal.config.JwtUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
public class Public {

    @Autowired
    productRepo productRepo;

    @GetMapping("/welcome")
    public ResponseEntity<Object> getWelcomeMsg(){
        String name = "rahulsharma";
        return ResponseEntity.ok(name);
    }

    //search
    @GetMapping("/product/search")
    public List<Product> getProduct(@RequestParam String keyword){
        if (keyword==null || keyword.isEmpty()){
            throw new CustomException("Invalid keyword" , HttpStatus.BAD_REQUEST);
        }
        return productRepo.findByProductNameContainingIgnoreCaseOrCategoryIdCategoryNameContainingIgnoreCase(keyword , keyword);
    }


    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtility jwtUtility;

    @PostMapping("/login")
    public ResponseEntity<Object> getLoginDetails(@RequestBody User1 user1) throws Exception{
        if(user1.getUserName()==null && user1.getUserPassword()==null){
            throw new CustomException("Hello" , HttpStatus.BAD_REQUEST );
        }
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user1.getUserName() , user1.getPassword()));
            String token = jwtUtility.generateKey(user1.getUserName());
            return ResponseEntity.ok(token);
        }catch (Exception e){
           throw new CustomException("Bad request" , HttpStatus.BAD_REQUEST);
        }
    }
}
