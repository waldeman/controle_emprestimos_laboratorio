package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.*;
import org.example.controle_emprestimos_laboratorio.persistencia.LerArquivos;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InicializarEmprestimos {
    public List<Emprestimo> inicializar(ListarItens listarItens, ListarPessoas listarPessoas) throws IOException {
        List<Emprestimo> emprestimos = new ArrayList<>();
        List<List<String>> matriz = LerArquivos.transformarArquivoEmMatriz("dados/emprestimos.csv");
        if (matriz.isEmpty()) {
            return emprestimos;
        }
        for (List<String> linha : matriz) {
            Pessoa pessoa = null;
            for (Pessoa pessoa1 : listarPessoas.getPessoas()) {
                if (pessoa1.getMatricula().equals(linha.getFirst())) {
                    pessoa = pessoa1;
                    break;
                }
            }
            Item item = null;

            for (Item item1 : listarItens.getItens()) {
                if (item1.getPatrimonio().equals(linha.get(3))) {
                    item = item1;
                    break;
                }
            }

            LocalDate dataLocal = LocalDate.parse(linha.get(5));
            Emprestimo emprestimo = new Emprestimo(pessoa, item, dataLocal);
            emprestimos.add(emprestimo);
        }
        return emprestimos;
    }
}
