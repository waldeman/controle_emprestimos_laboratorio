package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.*;
import org.example.controle_emprestimos_laboratorio.persistencia.Salvar;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CadastrarEmprestimo {
    public static void cadastrarEmprestimoNoArquivo(List<Emprestimo> emprestimos) throws IOException {
        List<List<String>> matriz = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            String matricula = emprestimo.getPessoa().getMatricula();
            String nome = emprestimo.getPessoa().getNome();
            String tipo;
            String patrimonio = emprestimo.getItem().getPatrimonio();
            String descricao = emprestimo.getItem().getDescricao();
            String data = emprestimo.getInicioDoEmprestimo().toString();

            if (emprestimo.getItem() instanceof Notebook) {
                tipo = "Notebook";
            } else if (emprestimo.getItem() instanceof Projetor) {
                tipo = "Projetor";
            } else {
                tipo = "Kit de componentes";
            }
            List<String> linha = new ArrayList<>();
            linha.add(matricula);
            linha.add(nome);
            linha.add(tipo);
            linha.add(patrimonio);
            linha.add(descricao);
            linha.add(data);
            matriz.add(linha);

        }
        Salvar.salvarEmprestimo(matriz, "dados/emprestimos.csv");

    }
    
}
