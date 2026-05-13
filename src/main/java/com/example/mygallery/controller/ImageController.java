package com.example.mygallery.controller;

import java.util.Base64;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.mygallery.Dto.ImageDto;
import com.example.mygallery.Dto.UserDto;
import com.example.mygallery.entity.Gallery;
import com.example.mygallery.entity.Image;
import com.example.mygallery.repository.GalleryRepo;
import com.example.mygallery.repository.ImageRepo;

import io.jsonwebtoken.io.IOException;
import jakarta.persistence.EntityManager;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ImageController {

    @Autowired
    EntityManager em;

    @Autowired
    GalleryRepo gr;

    @Autowired
    ImageRepo ir;

    @GetMapping("/allimages")
    @ResponseBody
    public Object getAllImages() {
        return ir.findAll().stream().map((i) -> (new ImageDto(i))).toList();
    }

    @GetMapping("/galleryimages")
    @ResponseBody
    public Object getMethodName(@RequestAttribute UserDto user, @RequestBody Map<String, String> req) {
        String galleryId = req.get("galleryId");
        if (galleryId == null) {
            return "no gallery id present";
        }

        Gallery gallery = gr.getById(galleryId);

        if (gallery == null) {
            return "not a valid gallery id";
        }

        if (!user.getUserId().equals(gallery.getUser().getUserId())) {
            return "you are not authorized to add images in this gallery";
        }

        try {
            return ir.findAll().stream().map((i) -> (new ImageDto(i))).toList();
        } catch (Exception e) {
            return "Internal server error";
        }

    }

    @PostMapping("/saveimage")
    @ResponseBody
    public Object saveImage(@RequestAttribute UserDto user,@RequestPart MultipartFile file,@RequestParam Map<String,String> req) {
        try {

            if(!req.containsKey("galleryId")){
                return "no gallery id found";
            }

            Gallery gallery = gr.getById(req.get("galleryId"));

            if(gallery == null){
                return "wrong gallery id";
            }

            if(!gallery.getUser().getUserId().equals(user.getUserId())){
                return "not authorized to add in tis gallery";
            }


            byte[] arr = file.getBytes();
            byte[] base64String = Base64.getEncoder().encode(arr);


            Image image = new Image();
            image.setData("data:" + file.getContentType() + ";base64," + new String(base64String));
            image.setName(file.getName());
            image.setGallery(gallery);

            return new ImageDto(ir.save(image));



        } catch (Exception e) {
            System.out.println(e);
            return "internal server error";
        }
    }

}
