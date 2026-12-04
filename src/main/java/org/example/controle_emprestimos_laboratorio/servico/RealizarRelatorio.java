package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.persistencia.GerarRelatorio;

import java.io.IOException;

public class RealizarRelatorio {
    public static void fazRelatorio(ListarItens itens, ListarPessoas pessoas, GerenciaEmprestimo emprestimos) throws IOException {
        GerarRelatorio.gerar(itens, pessoas, emprestimos, "dados/relatorio.txt");
    }
}
