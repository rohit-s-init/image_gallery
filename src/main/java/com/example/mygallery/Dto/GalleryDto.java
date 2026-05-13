package com.example.mygallery.Dto;

import com.example.mygallery.entity.Gallery;
import java.util.List;
public class GalleryDto {
    private String galleryId;

    private String name;

    private String userId;

    private List<ImageDto> images;

    public List<ImageDto> getImages() {
        return images;
    }

    public void setImages(List<ImageDto> images) {
        this.images = images;
    }

    public String getGalleryId() {
        return galleryId;
    }

    public void setGalleryId(String galleryId) {
        this.galleryId = galleryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public GalleryDto(Gallery gallery){
        this.galleryId = gallery.getGalleryId();
        this.userId = gallery.getUser().getUserId();
        this.name = gallery.getName();
        setImages(gallery.getImages().stream().map((i)->(new ImageDto(i))).toList());
    }

    public GalleryDto(){}

}
