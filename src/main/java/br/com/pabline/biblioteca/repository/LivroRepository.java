package br.com.pabline.biblioteca.repository;

import br.com.pabline.biblioteca.domain.Livro;

import java.util.List;

public interface LivroRepository {
    Livro salvar(Livro livro);
    List<Livro> listarTodos();
    Livro buscarPorId(int id);
    Livro buscarPorIsbn(String isbn);
    boolean deletar(int id);
    int contar();
}