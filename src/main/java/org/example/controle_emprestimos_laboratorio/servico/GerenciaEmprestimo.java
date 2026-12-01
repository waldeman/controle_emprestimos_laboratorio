package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.*;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GerenciaEmprestimo {
    private List<Emprestimo> emprestimos;

    public GerenciaEmprestimo() {
        this.emprestimos = new ArrayList<>();
    }

    public String adicionarEmprestimo(Pessoa pessoa, Item item, LocalDate date) {
        Emprestimo emprestimo = new Emprestimo(pessoa, item, date);
        for (Emprestimo emprestimo1: this.emprestimos) {
            if (emprestimo1.getItem().getIdItem() == emprestimo.getItem().getIdItem()) {
                return "Item já emprestado";
            }
        }
        emprestimos.add(emprestimo);

        return "Emprestimo realizado com sucesso!";
    }
    public String adicionarEmprestimo(Pessoa pessoa, Item item) {
        LocalDate date = LocalDate.now();
        return adicionarEmprestimo(pessoa, item, date);
    }

    public String registrarDevolucao(Item item) {

        for (Emprestimo emprestimo: emprestimos) {
            if (emprestimo.getItem().equals(item)) {
                double valorMulta = calcularMulta(emprestimo);
                emprestimos.remove(emprestimo);
                return "Empréstimo removido com sucesso | Valor multa: " + valorMulta;
            }
        }
        return "Empréstimo não encontrado";
    }
    public double calcularMulta(Emprestimo emprestimo) {

        return emprestimo.getItem().calcularMulta(emprestimo.getInicioDoEmprestimo());
    }
    public Emprestimo buscarEmprestimo(Item item) {
        for (Emprestimo emprestimo: emprestimos) {
            if (emprestimo.getItem().equals(item)) {
                return emprestimo;
            }
        }
        throw new IllegalArgumentException("Empréstimo não encontrado.");
    }
    public double calcularValorMultaTotal(){
        double valorTotal = 0;
        Mutavel mutavel;
        for (Emprestimo emprestimo : emprestimos) {
            mutavel = emprestimo.getItem();
            valorTotal += mutavel.calcularMulta(emprestimo.getInicioDoEmprestimo());
        }
        return valorTotal;
    }

    @Override
    public String toString() {
        String texto = "---------------- Emprestimos Em aberto ---------------- \n";
        if (emprestimos.isEmpty()) {
            texto += "Nenhum empréstimo em aberto.";
        } else {
            for (Emprestimo emprestimo : this.emprestimos) {
                texto += emprestimo.toString() + "\n";
            }
            texto += "Valor Total das Multas: " + calcularValorMultaTotal() + "\n";
        }
        return texto;
    }
}
