package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.modelo.KitDeComponentes;
import org.example.controle_emprestimos_laboratorio.modelo.Notebook;
import org.example.controle_emprestimos_laboratorio.persistencia.Salvar;

import java.io.IOException;

public class CadastrarItem {
    public static void cadastrarItemNoArquivo(Item item) throws IOException {
        String tipo;
        if (item instanceof Notebook) {
            tipo = "Notebook";
        } else if (item instanceof KitDeComponentes) {
            tipo = "Kit de componentes";
        } else {
            tipo = "Projetor";
        }
        String patrimonio = item.getPatrimonio();
        String descricao = item.getDescricao();
        Salvar.salvarItem(tipo, patrimonio, descricao, "dados/acervo.csv");
    }
}
