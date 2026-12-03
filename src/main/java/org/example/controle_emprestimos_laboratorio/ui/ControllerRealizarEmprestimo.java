package org.example.controle_emprestimos_laboratorio.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import org.example.controle_emprestimos_laboratorio.modelo.Emprestimo;
import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.modelo.Pessoa;
import org.example.controle_emprestimos_laboratorio.servico.GerenciaEmprestimo;
import org.example.controle_emprestimos_laboratorio.servico.ListarItens;
import org.example.controle_emprestimos_laboratorio.servico.ListarPessoas;

public class ControllerRealizarEmprestimo {
    private GerenciaEmprestimo gerenciaEmprestimo;
    private ListarPessoas listarPessoas;
    private ListarItens listarItens;
    @FXML
    private MenuButton menuPessoas;
    @FXML
    private MenuButton menuItens;
    private ControllerJanelaPrincipal controllerPrincipal;

    public void setAtributos(GerenciaEmprestimo gerenciaEmprestimo, ListarPessoas listarPessoas, ListarItens listarItens) {
        this.gerenciaEmprestimo = gerenciaEmprestimo;
        this.listarPessoas = listarPessoas;
        this.listarItens = listarItens;
    }
    public void inicializarMenuPessoa(){
        MenuItem menuItem;
        for (Pessoa pessoa : listarPessoas.getPessoas()){
            menuItem = new MenuItem(pessoa.toString());
            menuPessoas.getItems().add(menuItem);
        }
    }
    public void inicializarMenuItens(){
        MenuItem menuItem;
        for (Item item: listarItens.getItens()){
            if (gerenciaEmprestimo.getEmprestimos().isEmpty()){
                menuItem = new MenuItem(item.toString());
                menuItens.getItems().add(menuItem);
                continue;
            }
            for (Emprestimo emprestimo : gerenciaEmprestimo.getEmprestimos()){
                if (item.getIdItem() != emprestimo.getItem().getIdItem()){
                    menuItem = new MenuItem(item.toString());
                    menuItens.getItems().add(menuItem);
                }
            }

        }
    }
    @FXML
    public void cancelar(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }



    public void setControllerPrincipal(ControllerJanelaPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }
}
