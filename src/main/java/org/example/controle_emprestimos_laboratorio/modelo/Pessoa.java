package org.example.controle_emprestimos_laboratorio.modelo;

public class Pessoa {
    private String matricula;
    private String nome;
    private static int idPessoaAtual = 0;
    private int idPessoa;

    public Pessoa (String nome,String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.idPessoa = ++idPessoaAtual;
    }

    @Override
    public String toString() {
        return "[" + this.idPessoa + "] - " + nome + " | " + matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getIdPessoa() { return this.idPessoa; }

    public String getNome() {
        return nome;
    }
}
