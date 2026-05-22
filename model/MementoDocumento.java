package br.com.documento.model;

public class MementoDocumento {

    private String titulo;
    private String conteudo;
    private String autor;
    private String versao;

    public MementoDocumento(
            String titulo,
            String conteudo,
            String autor,
            String versao
    ) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor = autor;
        this.versao = versao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public String getAutor() {
        return autor;
    }

    public String getVersao() {
        return versao;
    }
}