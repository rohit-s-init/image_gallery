package com.example.mygallery.Dto;

import com.example.mygallery.entity.Image;

public class ImageDto {
    String imageId;

    private String name;

    private String data;

    private String galleryId;

    public String getGalleryId() {
        return galleryId;
    }

    public void setGalleryId(String galleryId) {
        this.galleryId = galleryId;
    }

    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public ImageDto() {
    }

    public ImageDto(Image image){
        setData(image.getData());
        setGalleryId(image.getGallery().getGalleryId());
        setImageId(image.getImageId());
        setName(image.getName());
    }
}
