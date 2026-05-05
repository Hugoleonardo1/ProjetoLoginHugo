package com.projetologinhugo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetologinhugo.entity.Login;
import com.projetologinhugo.repository.LoginRepository;

@Service
public class LoginService {

	private final LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}

	public List<Login> buscarPorName(String name) {
		return loginRepository.findByName(name);
	}

	public Login buscarPorUsername(String username) {
		return loginRepository.findByUsername(username);
	}

	public Login authenticate(String username, String password) {
		Login user = loginRepository.findByUsername(username);

		if (user != null && user.getPassword().equals(password)) {
			return user;
		}
		return null;
	}

	public Login salvar(Login login) {
		return loginRepository.save(login);
	}

	public List<Login> buscarTodos() {
		return loginRepository.findAll();
	}

	public Login buscarPorId(Long id) {
		Optional<Login> loginOptional = loginRepository.findById(id);
		return loginOptional.orElse(null);
	}

	public Login atualizar(Login login, Long id) {
		Optional<Login> loginOptional = loginRepository.findById(id);

		if (loginOptional.isPresent()) {
			Login loginBanco = loginOptional.get();
			BeanUtils.copyProperties(login, loginBanco, "id");
			return loginRepository.save(loginBanco);
		} else {
			return null;
		}
	}

	public boolean deletar(Long id) {
		Optional<Login> loginOptional = loginRepository.findById(id);
		if (loginOptional.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
