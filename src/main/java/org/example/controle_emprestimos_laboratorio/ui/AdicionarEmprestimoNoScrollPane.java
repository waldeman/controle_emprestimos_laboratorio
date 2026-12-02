package org.example.controle_emprestimos_laboratorio.ui;

import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import org.example.controle_emprestimos_laboratorio.modelo.Emprestimo;

import java.util.List;

public class AdicionarEmprestimoNoScrollPane {
    private ScrollPane scrollPane;
    private List<Emprestimo> emprestimos;

    public AdicionarEmprestimoNoScrollPane(ScrollPane scrollPane, List<Emprestimo> emprestimos) {
        this.scrollPane = scrollPane;
        this.emprestimos = emprestimos;
    }
    public void adicionarEmprestimo() {
        if (emprestimos == null || emprestimos.isEmpty()) {
            scrollPane.setContent(new Label("Nenhum Emprestimo em Aberto!"));
            return;
        }
        VBox vBox = new VBox(10);

        for  (Emprestimo emprestimo : emprestimos) {
            vBox.getChildren().add(new Label(emprestimo.toString()));
        }
        scrollPane.setContent(vBox);
    }
}
