package com.projsaep.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projsaep.entites.Login;
import com.projsaep.repositorys.LoginRepository;

@Service
public class LoginService {
	
	private final LoginRepository loginRepository;
	
	@Autowired
	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}
	
	public List<Login> getAllLogins() {
		return loginRepository.findAll();
	}
	
	public Login getLoginById(Long id) {
		Optional<Login> login = loginRepository.findById(id);
		return login.orElse(null);
	}
	
	public Login salvarLogin(Login login) {
		return loginRepository.save(login);
	}
	
	public Login updateLogin(Long id, Login updatedLogin) {
		Optional<Login> existingLogin = loginRepository.findById(id);
		if (existingLogin.isPresent()) {
			updatedLogin.setId(id);
			return loginRepository.save(updatedLogin);
		}
		return null;
	}
	
	public boolean deleteLogin(Long id) {
		Optional<Login> existingLogin = loginRepository.findById(id);
		if (existingLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;
	}
}