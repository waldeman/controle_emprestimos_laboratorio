package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.*;
import org.example.controle_emprestimos_laboratorio.persistencia.Salvar;

import java.io.IOException;

public class CadastrarEmprestimo {
    public static void cadastrarEmprestimoNoArquivo(Emprestimo emprestimo) throws IOException {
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
        Salvar.salvarEmprestimo(matricula, nome, tipo, patrimonio, descricao, data, "dados/emprestimos.csv");
    }
    
}
