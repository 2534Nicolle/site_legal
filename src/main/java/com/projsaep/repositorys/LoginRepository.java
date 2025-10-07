package com.projsaep.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projsaep.entites.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {

}
