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

import com.projetologinhugo.entity.Produtos;
import com.projetologinhugo.service.ProdutosService;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

	private final ProdutosService produtosService;

	public ProdutosController(ProdutosService produtosService) {
		this.produtosService = produtosService;
	}

	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Produtos>> buscarPorNome(@PathVariable String nome) {
		List<Produtos> produtos = produtosService.buscarPorNome(nome);
		return ResponseEntity.ok(produtos);
	}

	@GetMapping("/descricao/{descricao}")
	public ResponseEntity<List<Produtos>> buscarPorDescricao(@PathVariable String descricao) {
		List<Produtos> produtos = produtosService.buscarPorDescricao(descricao);
		return ResponseEntity.ok(produtos);
	}

	@GetMapping("/preco/{preco}")
	public ResponseEntity<List<Produtos>> buscarPorPreco(@PathVariable Double preco) {
		List<Produtos> produtos = produtosService.buscarPorPreco(preco);
		return ResponseEntity.ok(produtos);
	}

	@PostMapping
	public ResponseEntity<Produtos> salvar(@RequestBody Produtos produto) {
	    Produtos novoProduto = produtosService.salvar(produto);
	    return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
	}

	@GetMapping
	public ResponseEntity<List<Produtos>> buscarTodos() {
		List<Produtos> produtos = produtosService.buscarTodos();
		return ResponseEntity.ok(produtos);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produtos> buscarPorId(@PathVariable Long id) {
		Produtos produto = produtosService.buscarPorId(id);

		if (produto != null) {
			return ResponseEntity.ok(produto);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<Produtos> atualizar(@PathVariable Long id, @RequestBody Produtos produto) {
		Produtos atualizado = produtosService.atualizar(produto, id);

		if (atualizado != null) {
			return ResponseEntity.ok(atualizado);
		} else {
			return ResponseEntity.noContent().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		boolean apagado = produtosService.deletar(id);

		if (apagado) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}