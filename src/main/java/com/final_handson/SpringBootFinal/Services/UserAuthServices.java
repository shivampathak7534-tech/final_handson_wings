package com.final_handson.SpringBootFinal.Services;

import com.final_handson.SpringBootFinal.Model.User1;
import com.final_handson.SpringBootFinal.Repo.User1Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserAuthServices implements UserDetailsService {
    @Autowired
    User1Repo user1Repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User1 user1 =  user1Repo.findByUserName(username);
        if(user1==null){
            throw new UsernameNotFoundException("Invalid Username Please try with correct username");
        }else{
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String encodedPass  = encoder.encode(user1.getUserPassword());
            user1.setUserPassword(encodedPass);
            return user1;
        }
    }
}
