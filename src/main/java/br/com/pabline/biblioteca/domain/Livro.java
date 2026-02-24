package br.com.pabline.biblioteca.domain;

import java.time.Year;
import java.util.Objects;

public class Livro {
    private static int contadorId = 0;
    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro() {
    }

    public Livro( String titulo, String autor, String isbn, int anoPublicacao, boolean disponivel) {
        setAnoPublicacao(anoPublicacao);
        setAutor(autor);
        setId();
        setIsbn(isbn);
        setTitulo(titulo);
        setDisponivel(disponivel);
    }

    public Livro( String titulo, String autor, int anoPublicacao, boolean disponivel) {
        setAnoPublicacao(anoPublicacao);
        setAutor(autor);
        setTitulo(titulo);
        setDisponivel(disponivel);
    }

    public int getId() {
        return id;
    }

    public void setId() {
        this.id = contadorId;
        ++contadorId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().length() < 3) {
            throw new IllegalArgumentException("Título deve ter pelo menos 2 caracteres");
        }
        this.titulo = titulo.trim();
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().length() < 2) {
            throw new IllegalArgumentException("Nome do autor deve ter pelo menos 2 caracteres");
        }
        this.autor = autor.trim();
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {


            if (isbn == null) {
                throw new IllegalArgumentException("ISBN não pode ser nulo");
            }

            String isbnLimpo = isbn.replaceAll("[^0-9]", "");

            if (!isbnLimpo.matches("\\d{13}")) {
                throw new IllegalArgumentException("ISBN deve conter 13 dígitos");
            }

            this.isbn = isbnLimpo; // salva só números

    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        if (anoPublicacao <1500 || anoPublicacao> Year.now().getValue()) {
            throw new IllegalArgumentException("Isira um ano de publicação válido");
        }
        this.anoPublicacao =  anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Livro livro = (Livro) o;
        return Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", disponivel=" + disponivel +
                '}';
    }


    public String getIsbnFormatado() {
        return isbn.replaceAll("(\\d{3})(\\d)(\\d{5})(\\d{3})(\\d)",
                "$1-$2-$3-$4-$5");
    }
}
