package org.example.controle_emprestimos_laboratorio.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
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
    private String pessoa;
    private String item;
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
            menuItem.setOnAction(this::selecionarPessoa);
            menuPessoas.getItems().add(menuItem);
        }
    }
    public void inicializarMenuItens(){
        menuItens.getItems().clear();
        MenuItem menuItem;
        for (Item item: listarItens.getItens()){
            boolean emprestado = false;
            if (gerenciaEmprestimo.getEmprestimos().isEmpty()){
                menuItem = new MenuItem(item.toString());
                menuItem.setOnAction(this::selecionarItens);
                menuItens.getItems().add(menuItem);
                continue;
            }
            for (Emprestimo emprestimo : gerenciaEmprestimo.getEmprestimos()){
                if (item.getIdItem() == emprestimo.getItem().getIdItem()){
                    emprestado = true;
                    break;

                }
            }
            if (!emprestado){
                menuItem = new MenuItem(item.toString());
                menuItem.setOnAction(this::selecionarItens);
                menuItens.getItems().add(menuItem);
            }
        }
    }
    public void selecionarPessoa(ActionEvent actionEvent) {
        MenuItem menuItem = (MenuItem) actionEvent.getSource();
        pessoa = menuItem.getText();
        this.menuPessoas.setText(pessoa);
    }
    public void selecionarItens(ActionEvent actionEvent) {
        MenuItem menuItem = (MenuItem) actionEvent.getSource();
        item = menuItem.getText();
        this.menuItens.setText(item);
    }
    @FXML
    public void confirmar(ActionEvent actionEvent) {
        if (pessoa == null || item == null){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro!");
            alert.setHeaderText(null);
            alert.setContentText("Por favor, preencha todos os campos!");
            alert.showAndWait();
            return;
        }
        int indicePessoaInicial = pessoa.indexOf("[");
        int indicePessoaFinal = pessoa.indexOf("]");
        int indiceItemInicial = item.indexOf("[");
        int idiceItemFinal = item.indexOf("]");
        int idPessoa = Integer.parseInt(pessoa.substring(indicePessoaInicial + 1, indicePessoaFinal));
        int idItem = Integer.parseInt(item.substring(indiceItemInicial + 1, idiceItemFinal));
        this.gerenciaEmprestimo.adicionarEmprestimo(listarPessoas.buscarPessoa(idPessoa), listarItens.bucarItem(idItem));
        controllerPrincipal.setGerenciaEmprestimo(this.gerenciaEmprestimo);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Empréstimo");
        alert.setHeaderText(null);
        alert.setContentText("Empréstimo relizado com sucesso!");
        alert.showAndWait();
        controllerPrincipal.atualizarScrollPaneEmprestimos();
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.close();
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
