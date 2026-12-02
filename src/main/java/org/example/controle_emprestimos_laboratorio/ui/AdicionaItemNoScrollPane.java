package org.example.controle_emprestimos_laboratorio.ui;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.servico.ListarItens;

import java.util.ArrayList;
import java.util.List;

public class AdicionaItemNoScrollPane {
    private ListarItens listaItens;
    private ScrollPane scrollPane;
    public AdicionaItemNoScrollPane(ListarItens listaItens, ScrollPane scrollPane) {

        this.listaItens = listaItens;
        this.scrollPane = scrollPane;
        adicionarItens();
    }
    public void adicionarItens(){
        VBox vBoxConteudo = new VBox();
        for (Item item : listaItens.getItens()){
            vBoxConteudo.getChildren().add(new Label(item.toString()));
        }
        scrollPane.setContent(vBoxConteudo);


    }
}
