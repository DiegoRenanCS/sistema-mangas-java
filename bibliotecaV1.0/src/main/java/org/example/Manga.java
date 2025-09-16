package org.example;

public class Manga {

    private int id;
    private String nome;
    private String autor;
    private String descricao;
    private String categoria;
    private String genero;
    private String preco;

    public Manga(int id, String nome,String autor, String descricao, String categoria, String genero, String preco) {
        this.id = id;
        this.nome = nome;
        this.autor = autor;
        this.descricao = descricao;
        this.categoria = categoria;
        this.genero = genero;
        this.preco = preco;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public String getDescricao() {
        return descricao;
    }
    public void  setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public String getPreco() {
        return preco;
    }
    public void setPreco(String preco) {
        this.preco = preco;
    }
}
