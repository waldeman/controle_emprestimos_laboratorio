package org.example.controle_emprestimos_laboratorio.modelo;

import java.time.LocalDate;

public class Emprestimo {
    private Pessoa pessoa;
    private Item item;
    private LocalDate inicioDoEmprestimo;

    public Emprestimo(Pessoa pessoa, Item item) {
        this.pessoa = pessoa;
        this.item = item;
    }

    public Emprestimo (Pessoa pessoa, Item item,  LocalDate inicioDoEmprestimo) {
        this(pessoa, item);
       this.inicioDoEmprestimo = inicioDoEmprestimo;
    }

    public LocalDate getInicioDoEmprestimo() {
        return inicioDoEmprestimo;
    }

    public void setDiasEmprestado(LocalDate inicioDoEmprestimo) {

        this.inicioDoEmprestimo = inicioDoEmprestimo;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public Item getItem() {
        return item;
    }

    @Override
    public String toString() {
        String tipo = "";
        if (item instanceof Notebook) {
            tipo = "Notebook";
        } else if (item instanceof Projetor) {
            tipo = "Projetor";
        } else {
            tipo = "Kit de componentes";
        }
        return this.pessoa.toString() + " - " + "[" + this.getItem().getIdItem() + "] - " + tipo + " | " + this.getItem().getPatrimonio() + " | " + this.getItem().getDescricao() + " - " + this.inicioDoEmprestimo.plusDays(this.item.getPrazo());
    }
}
