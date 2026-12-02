package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.*;
import org.example.controle_emprestimos_laboratorio.persistencia.LerArquivos;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InicializarEmprestimos {
    public List<Emprestimo> inicializar() throws IOException {
        List<Emprestimo> emprestimos = new ArrayList<>();
        List<List<String>> matriz = LerArquivos.transformarArquivoEmMatriz("dados/emprestimos.csv");
        if(matriz.isEmpty()){
            return emprestimos;
        }
        for (List<String> linha:matriz) {
            Pessoa pessoa = new Pessoa(linha.get(0), linha.get(1));
            Item item;

            if (linha.get(2).equals("Notebook")) {
                Notebook notebook = new Notebook(linha.get(3),linha.get(4));
                item = notebook;
            } else if (linha.get(2).equals("Projetor")) {
                Projetor projetor = new Projetor(linha.get(3),linha.get(4));
                item = projetor;
            } else {
                KitDeComponentes kitDeComponentes = new KitDeComponentes(linha.get(3), linha.get(4));
                item = kitDeComponentes;
            }

            LocalDate dataLocal = LocalDate.parse(linha.get(5));
            Emprestimo emprestimo = new Emprestimo(pessoa, item, dataLocal);
            emprestimos.add(emprestimo);
        }
        return emprestimos;
    }
}
