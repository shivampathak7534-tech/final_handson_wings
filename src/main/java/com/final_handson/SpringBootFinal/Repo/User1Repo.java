package com.final_handson.SpringBootFinal.Repo;

import com.final_handson.SpringBootFinal.Model.User1;
import org.springframework.data.jpa.repository.JpaRepository;

public interface User1Repo extends JpaRepository<User1 , Integer> {
    User1 findByUserName(String username);
}
