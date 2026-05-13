package com.example.mygallery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mygallery.entity.Gallery;

@Repository
public interface GalleryRepo extends JpaRepository<Gallery,String> {
    
}
