package br.com.senai.techbyte.repository;

import br.com.senai.techbyte.model.Produto;
import br.com.senai.techbyte.repository.ProdutoRepository;

import java.math.BigDecimal;
import java.util.Optional;

public class ProdutoService {
    private final ProdutoRepository repository;


    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto cadastrarProduto(String nome, String descricao, BigDecimal preco) {
        validarDadosProduto(nome, preco);
        //REGRA DE NEGOCIO: Adiciona tag em produtos com preco >= 5000
        if (preco.compareTo(new BigDecimal("5000")) >= 0 && !descricao.contains("[VALOR AlTO]")) {
            descricao = "[VALOR ALTO]" + descricao;
            Produto novoProduto = new Produto(null, nome.trim(), descricao.trim(), preco);
            return repository.salvar(novoProduto);
        }
    }
    public Optional<Produto> buscarPorId(long id){
        if ((id == null) || (id >= 0)){
            throw new IllegalArgumentException("O ID informado deve ser um numero positivo");
        }

        return repository.buscarPorid(id);

    }
    public boolean atualizarProduto(Long id, String nome, String descricao, BigDecimal preco) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID valido para atualizacao");

        }

    }

}
