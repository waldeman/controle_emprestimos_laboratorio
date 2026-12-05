package org.example.controle_emprestimos_laboratorio.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import org.example.controle_emprestimos_laboratorio.modelo.Emprestimo;
import org.example.controle_emprestimos_laboratorio.servico.GerenciaEmprestimo;
import org.example.controle_emprestimos_laboratorio.servico.ListarItens;

public class ControllerRegistrarDevolucao {
    private GerenciaEmprestimo gerenciaEmprestimo;
    private ControllerJanelaPrincipal controllerPrincipal;
    private ListarItens listarItens;
    private String emprestimo;
    @FXML
    private MenuButton menuButton;

    @FXML
    public void confirmar(ActionEvent event){
        if (emprestimo == null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro!");
            alert.setHeaderText(null);
            alert.setContentText("Preencha todos os campos!");
            alert.showAndWait();
            return;
        }
        String[] partes = emprestimo.split("-");
        int iditem = Integer.parseInt(partes[2].replace("[" , "").replace("]" , "").trim());
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sucesso!");
        alert.setHeaderText(null);
        alert.setContentText(gerenciaEmprestimo.registrarDevolucao(listarItens.bucarItem(iditem)));
        alert.showAndWait();
        controllerPrincipal.setGerenciaEmprestimo(gerenciaEmprestimo);
        controllerPrincipal.atualizarScrollPaneEmprestimos();
        controllerPrincipal.setLabelMultaTotal(String.valueOf(gerenciaEmprestimo.calcularValorMultaTotal()));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    @FXML
    public void cancelar(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    public void inicializarEmprestimos(){
        for (Emprestimo emprestimo1 : gerenciaEmprestimo.getEmprestimos()){
            MenuItem menuItem = new MenuItem(emprestimo1.toString());
            menuItem.setOnAction(this::selecionarEmprestimo);
            menuButton.getItems().add(menuItem);
        }
    }
    public void selecionarEmprestimo(ActionEvent event) {
        MenuItem menuItem = (MenuItem) event.getSource();
        emprestimo = menuItem.getText();
        menuButton.setText(emprestimo);
    }
    public void setGerenciaEmprestimo(GerenciaEmprestimo gerenciaEmprestimo) {
        this.gerenciaEmprestimo = gerenciaEmprestimo;
    }

    public void setControllerPrincipal(ControllerJanelaPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }
    public void setListarItens(ListarItens listarItens) {
        this.listarItens = listarItens;
    }
}

