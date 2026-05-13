package com.example.mygallery.entity;

// import java.util.ArrayList;
import java.util.List;

import com.example.mygallery.Dto.UserDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
// import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class User {



    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public String userId;
    public String name;
    public String email;
    public String password;

	@OneToMany(mappedBy = "user")
	public List<Gallery> gallery;

	public List<Gallery> getGallery() {
		return gallery;
	}

	public void setGallery(List<Gallery> gallery) {
		this.gallery = gallery;
	}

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

    

    public User(){
        
    }


    public User(UserDto userDto){
        this.email = userDto.getEmail();
        this.password = userDto.getPassword();
        this.name = userDto.getName();
    }


}
