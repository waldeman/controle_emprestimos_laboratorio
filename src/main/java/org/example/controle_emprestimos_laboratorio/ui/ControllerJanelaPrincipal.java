package org.example.controle_emprestimos_laboratorio.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import org.example.controle_emprestimos_laboratorio.servico.InicialiazarItens;
import org.example.controle_emprestimos_laboratorio.servico.InicializarPessoas;
import org.example.controle_emprestimos_laboratorio.servico.ListarItens;
import org.example.controle_emprestimos_laboratorio.servico.ListarPessoas;

import java.io.IOException;

public class ControllerJanelaPrincipal {
    private ListarItens listarItens;
    private ListarPessoas listarPessoas;
    private InicialiazarItens inicialiazarItens;
    private InicializarPessoas inicializarPessoas;
    @FXML
    ScrollPane scrollPaneItens;

    public ControllerJanelaPrincipal() {
        this.inicializarPessoas = new InicializarPessoas();
        this.inicialiazarItens = new InicialiazarItens();
        try {
            this.listarItens = new ListarItens(inicialiazarItens.inicializar());
            this.listarPessoas = new ListarPessoas(inicializarPessoas.inicializar());
        } catch (IOException e) {
            System.out.println("Erro ao inicializar");
        }
    }

    @FXML
    public void initialize() {
        AdicionaItemNoScrollPane adicionaItemNoScrollPane = new AdicionaItemNoScrollPane(listarItens, scrollPaneItens);
    }
    @FXML
    public void novoEmprestimo(ActionEvent event){
        System.out.println("a");
    }
}
