package com.example.user_crud.repository;


	import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

	import com.example.user_crud.entity.UserEntity;





	public interface UserRepository extends JpaRepository <UserEntity,Long>{
		List<UserEntity> findByNameContainingIgnoreCase(String keyword);
	}
