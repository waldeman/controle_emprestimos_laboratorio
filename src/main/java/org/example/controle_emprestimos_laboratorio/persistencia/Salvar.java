package org.example.controle_emprestimos_laboratorio.persistencia;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Salvar {
    public static void salvarItem(String tipo, String patrimonio, String descricao, String caminho) throws IOException {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(caminho, true))){
            bufferedWriter.write(tipo + ";" + patrimonio + ";" + descricao);
            bufferedWriter.newLine();
        }catch (IOException e){
            throw new  IOException("Erro ao adicionar o item no arquivo!");
        }
    }

    public static void salvarEmprestimo(String matricula, String nome, String tipo, String patrimonio, String descricao, String data, String caminho) throws IOException {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(caminho, true))) {
            bufferedWriter.write(matricula + ";" + nome + ";" + tipo + ";" + patrimonio + ";" + descricao + ";" + data);
            bufferedWriter.newLine();
        } catch (IOException e) {
            throw new IOException("Erro ao adicionar empréstimo ao arquivo.");
        }
    }
}
