package com.example.user_crud.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.user_crud.entity.UserEntity;
import com.example.user_crud.repository.UserRepository;



@Controller
public class UserController {
	@Autowired
	UserRepository repository;
	
	
	@GetMapping("/")
	public String loadMain() {
		return "main.html";
	}
	
	@GetMapping("/add-user")
	public String loadAdduser() {
		return "add.html";
	}
    
	@PostMapping("/add-user")
	public String addUser(@ModelAttribute UserEntity user,ModelMap map){
		repository.save(user);
		map.put("message", "Record added successfully");
		return "main.html";
	}

	@GetMapping("/view-user")
	public String viewUser(ModelMap map) {
		List<UserEntity> user = repository.findAll();
		map.put("user", user);
		return "user.html";
	}
	
	@GetMapping("/delete")
	public String deleteUser(@RequestParam Long id, ModelMap map) {
		repository.deleteById(id);
		map.put("message","Data Deleted Success");
		return viewUser(map);	
}
	
	@GetMapping("/edit")
	public String editUser(@RequestParam Long id, ModelMap map) {
	 UserEntity user =repository.findById(id).orElseThrow();
		map.put("user",user);
		return "edit.html";
	
}
	
	@PostMapping("/update-user")
	public String updateUser(@ModelAttribute UserEntity user, ModelMap map) {
	 repository.save(user);
		map.put("message","Record Updated Success");
		return viewUser(map);
	}
	@GetMapping("/search-user")
	public String searchUser(@RequestParam("keyword") String keyword, ModelMap map) {
	    List<UserEntity> users = repository.findByNameContainingIgnoreCase(keyword);
	    map.put("user", users);
	    map.put("message", "Search results for: " + keyword);
	    return "user.html";
	}

}
