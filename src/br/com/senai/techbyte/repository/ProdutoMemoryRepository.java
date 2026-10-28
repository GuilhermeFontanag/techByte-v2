package br.com.senai.techbyte.repository;

import br.com.senai.techbyte.model.Produto;
import java.util.*;

public class ProdutoMemoryRepository implements ProdutoRepository {
    private final List <Produto> produtos = new ArrayList<>();
    private long proximoid = 1;

    @Override
    public Produto salvar(Produto produto) {
        Produto novo = new Produto(produto.getPreco(), produto.getNome(), produto.getDescricao(), proximoid++);
        produtos.add(novo);
        return novo;
    }

    @Override
    public List<Produto> listarTodos() {
        return Collections.unmodifiableList(produtos);
    }

    @Override
    public Optional<Produto> buscarPorid(long id) {
        return produtos.stream()
                .filter(p -> p.equals(id))
                .findFirst();
    }

    @Override
    public boolean atualizar(Produto produtoAtualizado) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId().equals(produtoAtualizado.getId())) {

            }
            return true;
        }
    }

    @Override
    public boolean deletar(Long id) {
        return produtos.removeIf(P -> P.getId().equals(id));
    }
}
