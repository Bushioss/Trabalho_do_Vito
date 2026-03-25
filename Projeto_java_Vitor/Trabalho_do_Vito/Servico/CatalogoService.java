package Trabalho_do_Vito.Servico;
import java.util.*;

import Trabalho_do_Vito.table.*;

public class CatalogoService {

private List<Livro> listaLivros = new ArrayList<>();

    public void cadastrarLivro(Livro livro){
        listaLivros.add(livro);
    }

    public void cadastrarExemplar(Exemplar exemplar){
        // Lógica para cadastrar um exemplar
    }
}
