package org.example.controle_emprestimos_laboratorio.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/org/example/controle_emprestimos_laboratorio/janela-principal.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        ControllerJanelaPrincipal janelaPrincipal = fxmlLoader.getController();
        stage.setTitle("Controle de Empréstimos");
        stage.setMaximized(true);
        stage.setResizable(false);
        scene.getStylesheets().add(getClass().getResource("/org/example/controle_emprestimos_laboratorio/estilo.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
        stage.setOnCloseRequest(event -> {
            janelaPrincipal.salvarEmprestimo();
        });
    }
}
