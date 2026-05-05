package com.projetologinhugo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetologinhugo.entity.Produtos;
import com.projetologinhugo.repository.ProdutosRepository;

@Service
public class ProdutosService {

	private final ProdutosRepository produtosRepository;

	public ProdutosService(ProdutosRepository produtosRepository) {
		this.produtosRepository = produtosRepository;
	}

	public List<Produtos> buscarPorNome(String nome) {
		return produtosRepository.findByNome(nome);
	}

	public List<Produtos> buscarPorDescricao(String descricao) {
		return produtosRepository.findByDescricao(descricao);
	}

	public List<Produtos> buscarPorPreco(Double preco) {
		return produtosRepository.findByPreco(preco);
	}

	public Produtos salvar(Produtos produtos) {
		return produtosRepository.save(produtos);
	}

	public List<Produtos> buscarTodos() {
		return produtosRepository.findAll();
	}

	public Produtos buscarPorId(Long id) {
		Optional<Produtos> produtoOptional = produtosRepository.findById(id);
		return produtoOptional.orElse(null);
	}

	public Produtos atualizar(Produtos produtos, Long id) {
		Optional<Produtos> produtoOptional = produtosRepository.findById(id);

		if (produtoOptional.isPresent()) {
			Produtos produtoBanco = produtoOptional.get();
			BeanUtils.copyProperties(produtos, produtoBanco, "id");
			return produtosRepository.save(produtoBanco);
		} else {
			return null;
		}
	}

	public boolean deletar(Long id) {
		Optional<Produtos> produtoOptional = produtosRepository.findById(id);
		if (produtoOptional.isPresent()) {
			produtosRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
