package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.Pessoa;

import java.util.List;

public class ListarPessoas {
    private List<Pessoa> pessoas;

    public ListarPessoas(List<Pessoa> pessoas) {
        this.pessoas = pessoas;
    }

    @Override
    public String toString() {
        String texto = "";
        for (Pessoa pessoa: this.pessoas) {
            texto += pessoa.toString() + "\n";
        }
        return texto;
    }
    public Pessoa buscarPessoa(int id) {
        if (id < 0 || id >= this.pessoas.size()) {
            throw new IllegalArgumentException("Pessoa não encontrada!");
        }

        return this.pessoas.get(id);
    }
}
