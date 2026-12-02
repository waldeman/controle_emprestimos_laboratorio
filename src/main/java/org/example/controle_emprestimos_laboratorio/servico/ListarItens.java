package org.example.controle_emprestimos_laboratorio.servico;

import org.example.controle_emprestimos_laboratorio.modelo.Item;
import org.example.controle_emprestimos_laboratorio.modelo.KitDeComponentes;
import org.example.controle_emprestimos_laboratorio.modelo.Notebook;
import org.example.controle_emprestimos_laboratorio.modelo.Projetor;

import java.util.List;

public class ListarItens {
    private List<Item> itens;

    public ListarItens(List<Item> itens) {
        this.itens = itens;
    }

    @Override
    public String toString() {
        String texto = "";
        String tipo = "";
        for (Item item : itens) {
            if (item instanceof Notebook){
                tipo = "Notebook";
            }else if (item instanceof Projetor){
                tipo = "Projetor";
            } else if (item instanceof KitDeComponentes) {
                tipo = "Kit de componetes";
            }
            texto += "[" + item.getIdItem() + "] - " + tipo + " | " + item.getPatrimonio() + " | " + item.getDescricao() + "\n";
        }
        return texto;
    }
    public Item bucarItem(int id) {
        for (Item item:this.itens) {
            if (item.getIdItem() == id) {
                return item;
            }
        }
        throw new IllegalArgumentException("Id não encontrado.");
    }

    public List<Item> getItens() {
        return itens;
    }
}
