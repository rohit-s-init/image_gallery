package com.example.mygallery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.mygallery.entity.Image;;

@Repository
public interface ImageRepo extends JpaRepository<Image,String>{
    
}
