package org.example.controle_emprestimos_laboratorio.ui;

import org.example.controle_emprestimos_laboratorio.modelo.Notebook;
import org.example.controle_emprestimos_laboratorio.modelo.Projetor;
import org.example.controle_emprestimos_laboratorio.servico.*;

import java.io.IOException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        InicialiazarItens inicialiazarItens = new InicialiazarItens();
        InicializarPessoas inicializarPessoas = new InicializarPessoas();
        GerenciaEmprestimo gerenciaEmprestimo = new GerenciaEmprestimo();
        ListarItens listarItens = null;
        ListarPessoas listarPessoas = null;

        try{
            listarPessoas = new ListarPessoas(inicializarPessoas.inicializar());
            listarItens = new ListarItens(inicialiazarItens.inicializar());
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        System.out.println(listarPessoas);
        System.out.println(listarItens);
        try {
            System.out.println(gerenciaEmprestimo.adicionarEmprestimo(
                    listarPessoas.buscarPessoa(6), listarItens.bucarItem(4)));
            System.out.println(gerenciaEmprestimo);
            System.out.println(gerenciaEmprestimo.adicionarEmprestimo(
                    listarPessoas.buscarPessoa(6), listarItens.bucarItem(4)));

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(gerenciaEmprestimo);
        try {
            System.out.println(gerenciaEmprestimo.registrarDevolucao(listarItens.bucarItem(4)));

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(gerenciaEmprestimo);
    }
}
