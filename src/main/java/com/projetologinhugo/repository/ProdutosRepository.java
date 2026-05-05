package com.projetologinhugo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetologinhugo.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
	
	List <Produtos> findByDescricao (String descricao);
	
	List <Produtos> findByNome (String nome);
	
	List <Produtos> findByPreco (Double preco);
	
	List <Produtos> findByUrl (String url);

}
