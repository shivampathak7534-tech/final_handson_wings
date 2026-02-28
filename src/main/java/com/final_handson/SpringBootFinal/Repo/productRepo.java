package com.final_handson.SpringBootFinal.Repo;

import com.final_handson.SpringBootFinal.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface productRepo extends JpaRepository<Product , Integer> {

    List<Product> findByProductNameContainingIgnoreCaseOrCategoryIdCategoryNameContainingIgnoreCase(String keyword, String keyword1);
}
