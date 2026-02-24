package br.com.pabline.biblioteca.repository;

import br.com.pabline.biblioteca.domain.Livro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Repository
public class LivroRepositoryMemoria implements LivroRepository{
    private final Map<Integer, Livro> livros = new HashMap<>();
    private  int posicao = 0;
    @Override
    public Livro salvar(Livro livro) {
        if(livro== null){
            System.out.printf("Livro nulo não pode ser salvo");
            return null;
        }

        livros.put(posicao ,livro);
        posicao++;
        return livro;

    }

    @Override
    public List<Livro> listarTodos() {
        return new ArrayList<>(livros.values());
    }

    @Override
    public Livro  buscarPorId(int id) {
        return livros.get(id);
    }

    @Override
    public Livro buscarPorIsbn(String isbn) {
        return livros.values().stream()
                .filter(livro -> isbn.equals(livro.getIsbn()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean deletar(int id) {
        livros.remove(id);
        return true;
    }

    @Override
    public int contar() {
        return livros.size();
    }
}
