package org.example.controle_emprestimos_laboratorio.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;
import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.persistencia.ApagarEmprestimos;
import org.example.controle_emprestimos_laboratorio.servico.*;

import java.io.IOException;

public class ControllerJanelaPrincipal {
    private ListarItens listarItens;
    private ListarPessoas listarPessoas;
    private GerenciaEmprestimo gerenciaEmprestimo;
    private InicialiazarItens inicialiazarItens;
    private InicializarPessoas inicializarPessoas;
    private InicializarEmprestimos inicializarEmprestimos;
    Stage stage;
    @FXML
    ScrollPane scrollPaneItens;
    @FXML
    ScrollPane scrollPaneEmprestimos;
    @FXML
    private Label labelMultaTotal;

    public ControllerJanelaPrincipal() {
        this.inicializarPessoas = new InicializarPessoas();
        this.inicialiazarItens = new InicialiazarItens();
        this.inicializarEmprestimos = new InicializarEmprestimos();
        try {
            this.listarItens = new ListarItens(inicialiazarItens.inicializar());
            this.listarPessoas = new ListarPessoas(inicializarPessoas.inicializar());
            this.gerenciaEmprestimo = new GerenciaEmprestimo(inicializarEmprestimos.inicializar(listarItens, listarPessoas));
        } catch (IOException e) {
            System.out.println("Erro ao inicializar");
        }
    }

    @FXML
    public void initialize() {
        atualizarScrollPaneItens();
        atualizarScrollPaneEmprestimos();
        labelMultaTotal.setText(String.valueOf(gerenciaEmprestimo.calcularValorMultaTotal()));
    }
    public void atualizarScrollPaneItens(){
        Item.setIdItemAtual(0);
        try {
            this.listarItens = new ListarItens(inicialiazarItens.inicializar());
        } catch (IOException e) {
            System.out.println("Erro ao inicializar");
        }
        AdicionaItemNoScrollPane adicionaItemNoScrollPane = new AdicionaItemNoScrollPane(listarItens, scrollPaneItens);
        adicionaItemNoScrollPane.adicionarItens();
    }
    public void atualizarScrollPaneEmprestimos(){

        AdicionarEmprestimoNoScrollPane adicionarEmprestimoNoScrollPane = new AdicionarEmprestimoNoScrollPane(scrollPaneEmprestimos, gerenciaEmprestimo.getEmprestimos());
        adicionarEmprestimoNoScrollPane.adicionarEmprestimo();
    }
    @FXML
    public void cadastrarItem(ActionEvent event) {
        stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/org/example/controle_emprestimos_laboratorio/cadastrar-item.fxml"));
        Scene scene = null;
        try {
            scene = new Scene(fxmlLoader.load(), 600, 400);
            ControllerCadastrarItem controller = fxmlLoader.getController();
            controller.setControllerPrincipal(this);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        stage.setTitle("Cadastrar Item");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    public void novoEmprestimo(ActionEvent event) {
        stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/org/example/controle_emprestimos_laboratorio/realizar-emprestimo.fxml"));
        Scene scene = null;
        try {
            scene = new Scene(fxmlLoader.load(), 600, 400);
            ControllerRealizarEmprestimo controllerRealizarEmprestimo = fxmlLoader.getController();
            controllerRealizarEmprestimo.setAtributos(gerenciaEmprestimo, listarPessoas, listarItens);
            controllerRealizarEmprestimo.setControllerPrincipal(this);
            controllerRealizarEmprestimo.inicializarMenuPessoa();
            controllerRealizarEmprestimo.inicializarMenuItens();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        stage.setTitle("Realizar Emprestimo");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    public void registraDevolucao(ActionEvent event) {
        if (gerenciaEmprestimo.getEmprestimos().isEmpty()){
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Sem empréstimos");
            alerta.setHeaderText(null);
            alerta.setContentText("Nenhum empréstimo em aberto!");
            alerta.showAndWait();
            return;
        }
        stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/org/example/controle_emprestimos_laboratorio/registrar-devolucao.fxml"));
        Scene scene = null;
        try {
            scene = new Scene(fxmlLoader.load(), 600, 400);
            ControllerRegistrarDevolucao controllerRegistrarDevolucao = fxmlLoader.getController();
            controllerRegistrarDevolucao.setControllerPrincipal(this);
            controllerRegistrarDevolucao.setGerenciaEmprestimo(gerenciaEmprestimo);
            controllerRegistrarDevolucao.setListarItens(listarItens);
            controllerRegistrarDevolucao.inicializarEmprestimos();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        stage.setTitle("Registrar Devolução");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void gerarRelatorio(ActionEvent evento) {
        try {
            RealizarRelatorio.fazRelatorio(listarItens, listarPessoas, gerenciaEmprestimo);
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("SUCESSO!");
            alerta.setHeaderText(null);
            alerta.setContentText("Relatório gerado com sucesso!");
            alerta.showAndWait();

        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("ERRO!");
            alerta.setHeaderText(null);
            alerta.setContentText("Não foi possível gerar relatório.");
            alerta.showAndWait();
        }
    }

    public void salvarEmprestimo() {
        if (this.gerenciaEmprestimo.getEmprestimos().isEmpty()) {
            ApagarEmprestimos.apagarEmprestimo();
            return;
        }
        try {
            SalvarEmprestimo.salvar(this.gerenciaEmprestimo);
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("ERRO!");
            alerta.setHeaderText(null);
            alerta.setContentText("Erro ao salvar.");
            alerta.showAndWait();
        }
    }

    public void setGerenciaEmprestimo(GerenciaEmprestimo gerenciaEmprestimo) {
        this.gerenciaEmprestimo = gerenciaEmprestimo;
    }

    public void setLabelMultaTotal(String multaTotal) {
        this.labelMultaTotal.setText(multaTotal);
    }
}










