package org.example.controle_emprestimos_laboratorio.ui;

import org.example.controle_emprestimos_laboratorio.modelo.Notebook;
import org.example.controle_emprestimos_laboratorio.modelo.Projetor;
import org.example.controle_emprestimos_laboratorio.servico.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        InicialiazarItens inicialiazarItens = new InicialiazarItens();
        InicializarPessoas inicializarPessoas = new InicializarPessoas();
        GerenciaEmprestimo gerenciaEmprestimo = new GerenciaEmprestimo();
        ListarItens listarItens = null;
        ListarPessoas listarPessoas = null;
        try {
            CadastrarItem.cadastrarItemNoArquivo(new Projetor("path-2003", "Projetor Secreto"));
            CadastrarItem.cadastrarItemNoArquivo(new Notebook("path-2004", "Positivo"));
            CadastrarItem.cadastrarItemNoArquivo(new Projetor("path-2005", "Caixa de Ferramentas"));
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

        try {
            listarItens = new ListarItens(inicialiazarItens.inicializar());
            listarPessoas = new ListarPessoas(inicializarPessoas.inicializar());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        System.out.println(listarItens);
        System.out.println(listarPessoas);
        LocalDate localDate = LocalDate.of(2026, 11, 10);

        try{
            //Emprestimo correto
            System.out.println(gerenciaEmprestimo.adicionarEmprestimo(listarPessoas.buscarPessoa(7), listarItens.bucarItem(6), localDate));
            System.out.println(gerenciaEmprestimo.adicionarEmprestimo(listarPessoas.buscarPessoa(4), listarItens.bucarItem(8), localDate));
            //Emprestimo com item repetido
            System.out.println(gerenciaEmprestimo.adicionarEmprestimo(listarPessoas.buscarPessoa(4), listarItens.bucarItem(6), localDate));

            System.out.println(gerenciaEmprestimo.adicionarEmprestimo(listarPessoas.buscarPessoa(2), listarItens.bucarItem(9)));

            System.out.println(gerenciaEmprestimo.buscarEmprestimo(listarItens.bucarItem(10)));

            System.out.println(gerenciaEmprestimo.registrarDevolucao(listarItens.bucarItem(8)));
            System.out.println(gerenciaEmprestimo.registrarDevolucao(listarItens.bucarItem(8)));

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        System.out.println(gerenciaEmprestimo);

    }

}
