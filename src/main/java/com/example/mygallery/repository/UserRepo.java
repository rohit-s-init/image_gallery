package com.example.mygallery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.mygallery.entity.*;

@Repository
public interface UserRepo extends JpaRepository<User,String> {

    public User getByEmailAndPassword(String email,String password);
    
}
