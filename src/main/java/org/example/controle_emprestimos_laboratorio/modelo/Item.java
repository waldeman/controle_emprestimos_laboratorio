package org.example.controle_emprestimos_laboratorio.modelo;

public abstract class Item implements Multavel {
    private String descricao;
    private String patrimonio;
    private int prazo;
    private static int idItemAtual = 0;
    private int idItem;

    public Item(String patrimonio, String descricao, int prazo) {
        this.descricao = descricao;
        this.patrimonio = patrimonio;

        this.prazo = prazo;
        this.idItem = ++idItemAtual;
    }

    @Override
    public String toString() {
        return "[" + this.idItem + "] - " + this.patrimonio + " | " + this.descricao;
    }

    public int getPrazo() {
        return prazo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public int getIdItem() { return idItem; }

    public static void setIdItemAtual(int idItemAtual) {
        Item.idItemAtual = idItemAtual;
    }
}
