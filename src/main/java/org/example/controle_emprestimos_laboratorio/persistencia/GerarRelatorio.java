package org.example.controle_emprestimos_laboratorio.persistencia;

import org.example.controle_emprestimos_laboratorio.modelo.Emprestimo;
import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.modelo.Pessoa;
import org.example.controle_emprestimos_laboratorio.servico.GerenciaEmprestimo;
import org.example.controle_emprestimos_laboratorio.servico.ListarItens;
import org.example.controle_emprestimos_laboratorio.servico.ListarPessoas;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GerarRelatorio {
    public static void gerar(ListarItens itens, ListarPessoas pessoas, GerenciaEmprestimo emprestimos, String caminho) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(caminho))) {
            escritor.write("------------- Acervo -------------");
            escritor.newLine();
            for (Item item: itens.getItens()) {
                escritor.write(item.toString());
                escritor.newLine();
            }

            escritor.write("------------- Pessoas -------------");
            escritor.newLine();
            for (Pessoa pessoa: pessoas.getPessoas()) {
                escritor.write(pessoa.toString());
                escritor.newLine();
            }

            escritor.write("------------- Empréstimos -------------");
            escritor.newLine();
            if (emprestimos.getEmprestimos().isEmpty()) {
                escritor.write("Não há nenhum empréstimo em aberto.");
                return;
            }
            for (Emprestimo emprestimo: emprestimos.getEmprestimos()) {
                escritor.write(emprestimo.toString());
                escritor.newLine();
            }

        } catch (IOException e) {
            throw new IOException("Não possível acessar o arquivo.");
        }
    }
}
