package com.example.mygallery.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.mygallery.Dto.GalleryDto;
import com.example.mygallery.Dto.UserDto;
import com.example.mygallery.entity.Gallery;
import com.example.mygallery.entity.User;
import com.example.mygallery.repository.GalleryRepo;
// import com.example.mygallery.entity.User;
import com.example.mygallery.repository.UserRepo;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import tools.jackson.databind.ObjectMapper;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GalleryController {

    @Autowired
    EntityManager em;

    @Autowired
    UserRepo ur;

    @Autowired
    GalleryRepo gr;

    @PostMapping("/makegallery")
    @ResponseBody
    @Transactional
    public Object makeGallery(@RequestAttribute UserDto user, @RequestBody Map<String, String> request) {

        String galleryName = request.get("name");

        if (galleryName == null) {
            return "name not found";
        }

        if (user == null) {
            return "user with the provided id not found";
        }

        Gallery gallery2 = new Gallery();
        gallery2.setName(galleryName);
        gallery2.setUser(ur.getById(user.getUserId()));

        return new GalleryDto(em.merge(gallery2));

    }

    @GetMapping("/allgalleries")
    @ResponseBody
    public List<GalleryDto> getAllGalleries() {
        return em.createQuery("select g from Gallery g", Gallery.class).getResultList().stream()
                .map((g) -> (new GalleryDto(g))).toList();
    }

    @GetMapping("/mygalleries")
    @ResponseBody
    public List<GalleryDto> getMyGalleries(@RequestAttribute UserDto user) {
        return em.createQuery("select g from Gallery g where g.user.userId = :usrid", Gallery.class).setParameter("usrid", user.getUserId()).getResultList().stream()
                .map((g) -> (new GalleryDto(g))).toList();
    }



    @Transactional
    public void updateGallery(Gallery gallery){
        em.merge(gallery);
    }
    
    @PutMapping("/updategallery")
    @ResponseBody
    @Transactional
    public Object postMethodName(@RequestAttribute UserDto user,@RequestBody Map<String,String> req) {
        
        if(!req.containsKey("name")){
            return "no name present";
        }
        if(!req.containsKey("id")){
            return "no name present";
        }

        String name = req.get("name");
        String id = req.get("id");
        User userExample = ur.getById(user.getUserId());

        Gallery example = new Gallery();

        example.setGalleryId(id);
        example.setUser(userExample);

        if(!gr.exists(Example.of(example))){

            return "you are not authorized"+new ObjectMapper().writeValueAsString(new GalleryDto(example));
        }

        example.setName(name);

        try {
            return new GalleryDto(em.merge(example));
        } catch (Exception e) {
            return e;
        }
        
    }
    

}
