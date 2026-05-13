package com.example.mygallery.Dto;

import java.util.List;

import com.example.mygallery.entity.User;

public class UserDto {
    public String userId;
    public String name;
    public String email;
    public String password;
	public List<GalleryDto> gallery;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}


	public UserDto(User user){
		setEmail(user.getEmail());
		setName(user.getName());
		setPassword(null);
		setUserId(user.getUserId());
		this.gallery = user.getGallery().stream().map((g)->{
			return new GalleryDto(g);
		}).toList();
	}

	public UserDto(){}

}
