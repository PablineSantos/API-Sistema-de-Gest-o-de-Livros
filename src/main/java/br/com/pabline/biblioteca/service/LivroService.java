package br.com.pabline.biblioteca.service;

import br.com.pabline.biblioteca.domain.Livro;
import br.com.pabline.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository repository;
    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public Livro cadastrarLivro(String titulo, String autor, String isbn, int anoPublicacao, boolean disponivel) {
        Livro livro = new Livro(titulo, autor, isbn, anoPublicacao, disponivel);
        if (repository.buscarPorIsbn(isbn) != null){
            throw new RuntimeException("Livro com ISBN " + isbn + " já existe");
        }
        return repository.salvar(livro);
    }

    public List<Livro> listarLivros() {
        return repository.listarTodos();
    }

    public Livro buscarPorId(int id) {
        Livro livro = repository.buscarPorId(id);
        if (livro == null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        return repository.buscarPorId(id);
    }

    public boolean atualizarLivro(int id, String titulo, String autor, int anoPublicacao, boolean disponivel) {

        Livro livroExistente = repository.buscarPorId(id);

        if (livroExistente == null) {
            throw new RuntimeException("Livro com id " + id + " não encontrado");
        }

        livroExistente.setTitulo(titulo);
        livroExistente.setAutor(autor);
        livroExistente.setAnoPublicacao(anoPublicacao);
        livroExistente.setDisponivel(disponivel);

        return true;
    }

    public boolean removerLivro(int id){
        Livro livro = repository.buscarPorId(id);
        if (livro == null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        return repository.deletar(id);
    }
    public boolean marcarComoIndisponivel(int id){
        Livro livro = repository.buscarPorId(id);
        if(livro== null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        livro.setDisponivel(false);
        return false;   }

    public boolean marcarComoDisponivel(int id){
        Livro livro = repository.buscarPorId(id);
        if(livro== null){
            throw  new RuntimeException("Livro com id " + id + " não encontrado");
        }
        livro.setDisponivel(true);
        return true;
    }
}