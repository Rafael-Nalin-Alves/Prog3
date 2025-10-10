package Aula2;

import java.util.ArrayList;
import java.util.Iterator;

public class GerenciarAlunos {
    public static void main(String[] args) {
        ArrayList<String> nomesAlunos = new ArrayList<>();

        nomesAlunos.add("Rafael");
        nomesAlunos.add("Tales");
        nomesAlunos.add("Edilayne");
        nomesAlunos.add("Gabriel");
        nomesAlunos.add("Lui");

        System.out.println("\nLista Nomes");

        Iterator<String> it = nomesAlunos.iterator();

        while(it.hasNext()){
            String nome = it.next();
            System.out.println(nome);
        }

        System.out.println("\nRemove Aluno");

        nomesAlunos.remove("Lui");

        System.out.println("\nLista de Nomes Atualizada");

        for (String nome : nomesAlunos){
            System.out.println(nome);
        }
        
    }
}
