package com.example.user_crud.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Entity
@Getter
@Setter
@ToString
public class UserEntity {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Long id;
	private String rollNo;
	private String name;
	private String description;
	private String imageUrl;
	private String gender;
	private String email;
	private String password;
	private String religion;
	private String address;
	private String actions;
}

	       
	    

	  
	

