package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.*;
import org.example.controle_emprestimos_laboratorio.persistencia.Salvar;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SalvarEmprestimo {
    public static void salvar(GerenciaEmprestimo gerenciaEmprestimo) throws IOException {
        List<List<String>> matriz = new ArrayList<>();
        List<String> linha = new ArrayList<>();

        for (Emprestimo emprestimo:gerenciaEmprestimo.getEmprestimos()) {
            Pessoa pessoa = emprestimo.getPessoa();
            Item item =emprestimo.getItem();
            linha.add(pessoa.getMatricula());
            linha.add(pessoa.getNome());
            if (item instanceof Notebook) {
                linha.add("Notebook");
            } else if (item instanceof Projetor) {
                linha.add("Projetor");
            } else {
                linha.add("Kit de componentes");
            }
            linha.add(item.getPatrimonio());
            linha.add(item.getDescricao());
            linha.add(emprestimo.getInicioDoEmprestimo().toString());
            matriz.add(linha);
            linha.clear();
        }
        Salvar.salvarEmprestimo(matriz, "dados/emprestimos.csv");
    }
}
