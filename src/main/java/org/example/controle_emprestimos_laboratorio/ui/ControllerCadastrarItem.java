package org.example.controle_emprestimos_laboratorio.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.modelo.KitDeComponentes;
import org.example.controle_emprestimos_laboratorio.modelo.Notebook;
import org.example.controle_emprestimos_laboratorio.modelo.Projetor;
import org.example.controle_emprestimos_laboratorio.servico.CadastrarItem;

import java.io.IOException;

public class ControllerCadastrarItem {
    private ControllerJanelaPrincipal controllerJanelaPrincipal;
    private String tipo;
    @FXML
    private MenuButton menuButton;
    @FXML
    private TextField textoPatrimonio;
    @FXML
    private TextField textoDescricao;
    @FXML
    public void cancelar(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    @FXML
    public void selecionarTipo(ActionEvent event){
        MenuItem menuItem = (MenuItem) event.getSource();
        tipo = menuItem.getText();
        menuButton.setText(tipo);

    }
    @FXML
    public void confirmar(ActionEvent event) {
        if(tipo == null || textoPatrimonio.getText().isEmpty() || textoDescricao.getText().isEmpty()){
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro!");
            alerta.setHeaderText(null);
            alerta.setContentText("Todos os campos devem estar preenchidos!");
            alerta.showAndWait();
            return;
        }
        Item item;
        if (tipo.equals("Notebook")){
            item = new Notebook(textoPatrimonio.getText(), textoDescricao.getText());
        } else if (tipo.equals("Projetor")) {
            item = new Projetor(textoPatrimonio.getText(), textoDescricao.getText());
        }else {
            item = new KitDeComponentes(textoPatrimonio.getText(), textoDescricao.getText());
        }
        try {
            CadastrarItem.cadastrarItemNoArquivo(item);
            controllerJanelaPrincipal.atualizarScrollPaneItens();
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Sucesso!");
            alerta.setHeaderText(null);
            alerta.setContentText("Item cadastrado com sucesso!");
            alerta.showAndWait();

        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro!");
            alerta.setHeaderText(null);
            alerta.setContentText("Erro ao cadastrar Item!");
            alerta.showAndWait();
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    public void setControllerPrincipal(ControllerJanelaPrincipal controllerPrincipal){
        this.controllerJanelaPrincipal = controllerPrincipal;
    }


}
