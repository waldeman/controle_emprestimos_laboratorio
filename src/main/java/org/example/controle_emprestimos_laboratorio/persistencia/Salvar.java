package org.example.controle_emprestimos_laboratorio.persistencia;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Salvar {
    public static void salvarItem(String tipo, String patrimonio, String descricao, String caminho) throws IOException {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(caminho, true))){
            bufferedWriter.write(tipo + ";" + patrimonio + ";" + descricao);
            bufferedWriter.newLine();
        }catch (IOException e){
            throw new  IOException("Erro ao adicionar o item no arquivo!");
        }
    }

    public static void salvarEmprestimo(List<List<String>> matriz, String caminho) throws IOException {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(caminho))) {
            for (List<String> linha : matriz) {
                bufferedWriter.write(matriz.get(0) + ";" + matriz.get(1) + ";" + matriz.get(2) + ";" + matriz.get(3) + ";" + matriz.get(4) + ";" + matriz.get(5));
                bufferedWriter.newLine();
            }

        } catch (IOException e) {
            throw new IOException("Erro ao adicionar empréstimo ao arquivo.");
        }
    }
}
