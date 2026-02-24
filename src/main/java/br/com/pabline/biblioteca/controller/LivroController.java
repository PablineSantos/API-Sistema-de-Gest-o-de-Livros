package br.com.pabline.biblioteca.controller;

import br.com.pabline.biblioteca.domain.Livro;
import br.com.pabline.biblioteca.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {
    @Autowired
    private LivroService livroService;

    @PostMapping
    public Livro cadastrarLivro(@RequestBody Livro livro) {
        return livroService.cadastrarLivro(livro.getTitulo(), livro.getAutor(), livro.getIsbn(), livro.getAnoPublicacao(), livro.isDisponivel());
    }

    @GetMapping
    public List<Livro> listarLivros() {
        return livroService.listarLivros();
    }

    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable int id) {
        return livroService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public boolean atualizarLivro(@PathVariable int id,    @RequestBody Livro livro) {
        return livroService.atualizarLivro(id, livro.getTitulo(), livro.getAutor(), livro.getAnoPublicacao(), livro.isDisponivel()
        );
    }

    @PatchMapping("/{id}/indisponivel")
    public  boolean marcarComoIndisponivel(@PathVariable int id){
        return livroService.marcarComoIndisponivel(id);
    }

    @PatchMapping("/{id}/disponivel")
    public  boolean marcarComoDisponivel(@PathVariable int id){
        return livroService.marcarComoDisponivel(id);
    }

    @DeleteMapping("/{id}")
    public boolean removerLivro(@PathVariable int id){
        return livroService.removerLivro(id);
    }


}
