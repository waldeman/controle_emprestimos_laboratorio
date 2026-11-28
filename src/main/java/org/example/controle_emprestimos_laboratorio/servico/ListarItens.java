package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.modelo.KitDeComponentes;
import org.example.controle_emprestimos_laboratorio.modelo.Notebook;
import org.example.controle_emprestimos_laboratorio.modelo.Projetor;

import java.util.List;

public class ListarItens {
    private List<Item> items;

    public ListarItens(List<Item> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        String texto = "";
        String tipo = "";
        for (Item item : items) {
            if (item instanceof Notebook){
                tipo = "Notebook";
            }else if (item instanceof Projetor){
                tipo = "Projetor";
            } else if (item instanceof KitDeComponentes) {
                tipo = "Kit de componetes";
            }
            texto += tipo + " " + item.toString() + "\n";
        }
        return texto;
    }
    public Item bucarItem(int id) {
        if (id < 0 || id >= this.items.size()) {
            throw new IllegalArgumentException("Pessoa não encontrada!");
        }
        return this.items.get(id);
    }
}
