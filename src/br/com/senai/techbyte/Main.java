package br.com.senai.techbyte;

import br.com.senai.techbyte.controller.ProdutoController;
import br.com.senai.techbyte.repository.ProdutoMemoryRepository;
import br.com.senai.techbyte.repository.ProdutoRepository;
import br.com.senai.techbyte.service.ProdutoService;
import br.com.senai.techbyte.view.ProdutoConsoleView;

public class Main {

    static void main() {
        //1 instancia o repositorio concreto na memoria
        ProdutoRepository repository = new ProdutoMemoryRepository();


        //2 injeta o repositorio na camada service (regras de negocio)
        ProdutoService service = new ProdutoService(repository);

        //3 injetar service no controler
        ProdutoController controller = new ProdutoController(service);

        //4 injetar o controler na view
        ProdutoConsoleView view = new ProdutoConsoleView(controller);
        //5 Disparar a aplicacao


    }
}
