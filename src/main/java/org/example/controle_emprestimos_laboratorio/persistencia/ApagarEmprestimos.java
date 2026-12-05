package org.example.controle_emprestimos_laboratorio.persistencia;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ApagarEmprestimos {
    public static void apagarEmprestimo(){
        try (BufferedWriter br = new BufferedWriter(new FileWriter("dados/emprestimos.csv"))){
            br.write("");

        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
