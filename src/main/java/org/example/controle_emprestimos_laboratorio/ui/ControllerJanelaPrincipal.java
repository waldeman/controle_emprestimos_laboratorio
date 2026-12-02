package org.example.controle_emprestimos_laboratorio.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import org.example.controle_emprestimos_laboratorio.servico.*;

import java.io.IOException;

public class ControllerJanelaPrincipal {
    private ListarItens listarItens;
    private ListarPessoas listarPessoas;
    private GerenciaEmprestimo gerenciaEmprestimo;
    private InicialiazarItens inicialiazarItens;
    private InicializarPessoas inicializarPessoas;
    private InicializarEmprestimos inicializarEmprestimos;
    @FXML
    ScrollPane scrollPaneItens;
    @FXML
    ScrollPane scrollPaneEmprestimos;

    public ControllerJanelaPrincipal() {
        this.inicializarPessoas = new InicializarPessoas();
        this.inicialiazarItens = new InicialiazarItens();
        this.inicializarEmprestimos = new InicializarEmprestimos();
        try {
            this.listarItens = new ListarItens(inicialiazarItens.inicializar());
            this.listarPessoas = new ListarPessoas(inicializarPessoas.inicializar());
            this.gerenciaEmprestimo = new GerenciaEmprestimo(inicializarEmprestimos.inicializar());
        } catch (IOException e) {
            System.out.println("Erro ao inicializar");
        }
    }

    @FXML
    public void initialize() {
        AdicionaItemNoScrollPane adicionaItemNoScrollPane = new AdicionaItemNoScrollPane(listarItens, scrollPaneItens);
        AdicionarEmprestimoNoScrollPane adicionarEmprestimoNoScrollPane = new AdicionarEmprestimoNoScrollPane(scrollPaneEmprestimos, gerenciaEmprestimo.getEmprestimos());
        adicionaItemNoScrollPane.adicionarItens();
        adicionarEmprestimoNoScrollPane.adicionarEmprestimo();
    }
    @FXML
    public void novoEmprestimo(ActionEvent event){
        System.out.println("a");
    }
}
