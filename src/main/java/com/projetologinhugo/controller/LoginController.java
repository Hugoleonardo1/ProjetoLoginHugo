package com.projetologinhugo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetologinhugo.entity.Login;
import com.projetologinhugo.service.LoginService;

@RestController
@RequestMapping("/users")
public class LoginController {

	    private final LoginService loginService;

	    public LoginController(LoginService loginService) {
	        this.loginService = loginService;
	    }

	    @GetMapping("/name/{name}")
	    public ResponseEntity<List<Login>> buscarPorName(@PathVariable String name) {
	        List<Login> logins = loginService.buscarPorName(name);
	        return ResponseEntity.ok(logins);
	    }

	    @GetMapping("/username/{username}")
	    public ResponseEntity<Login> buscarPorUsername(@PathVariable String username) {
	        Login login = loginService.buscarPorUsername(username);

	        if (login != null) {
	            return ResponseEntity.ok(login);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    @PostMapping("/")
	    public ResponseEntity<Login> salvar(@RequestBody Login login) {
	        Login salvarLogin = loginService.salvar(login);
	        return ResponseEntity.status(HttpStatus.CREATED).body(salvarLogin);
	    }

	    @GetMapping
	    public ResponseEntity<List<Login>> buscarTodos() {
	        List<Login> logins = loginService.buscarTodos();
	        return ResponseEntity.ok(logins);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Login> buscarPorId(@PathVariable Long id) {
	        Login login = loginService.buscarPorId(id);

	        if (login != null) {
	            return ResponseEntity.ok(login);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Login> atualizar(@PathVariable Long id, @RequestBody Login login) {
	        Login atualizado = loginService.atualizar(login, id);

	        if (atualizado != null) {
	            return ResponseEntity.ok(atualizado);
	        } else {
	            return ResponseEntity.noContent().build();
	        }
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> apagar(@PathVariable Long id) {
	        boolean apagado = loginService.deletar(id);

	        if (apagado) {
	            return ResponseEntity.noContent().build();
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    @PostMapping("/auth")
	    public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {

	        Login authenticatedUser = loginService.authenticate(
	            loginDetails.getUsername(),
	            loginDetails.getPassword()
	        );

	        if (authenticatedUser != null) {
	            authenticatedUser.setPassword(null); 
	            return ResponseEntity.ok(authenticatedUser);
	        }

	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	    }
	}