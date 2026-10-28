package br.com.senai.techbyte.repository;

import br.com.senai.techbyte.model.Produto;
import java.util.*;
public interface ProdutoRepository {
    Produto salvar(Produto produto);
    List <Produto> listarTodos();
    Optional < Produto> buscarPorid(Long id);
    boolean atualizar(Produto produto);
    boolean deletar(Long id);













}
