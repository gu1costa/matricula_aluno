package br.com.detran.matricula_aluno.model;

public class Aluno {

    private int id;
    private String nome;
    private String email;
    private double media;

    public Aluno(){}

    public Aluno(int id, String nome, String email, double media) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.media = media;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }
}
