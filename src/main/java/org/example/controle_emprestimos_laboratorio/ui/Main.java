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
        LocalDate dataLocal = LocalDate.of(2026, 11, 20);
        System.out.println(listarPessoas);
        System.out.println(listarItens);
        System.out.println(gerenciaEmprestimo.adicionarEmprestimo(
                listarPessoas.buscarPessoa(2), listarItens.bucarItem(1), dataLocal));
        System.out.println(gerenciaEmprestimo.adicionarEmprestimo(
                listarPessoas.buscarPessoa(3), listarItens.bucarItem(5), dataLocal));

        System.out.println(gerenciaEmprestimo);
    }
}
