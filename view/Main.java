package br.edu.fatecpg.associacao.view;

import br.edu.fatecpg.associacao.model.*;
import java.util.List;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        
        System.out.println();
        System.out.println("Exibindo ARRAY LIST<>");
        System.out.println();

        // Lista com tipos variados (não recomendada em uso real)
        List<Object> qualquerCoisa = new ArrayList<>();
        qualquerCoisa.add(1);
        qualquerCoisa.add("Ale");
        qualquerCoisa.add('a');
        System.out.println(qualquerCoisa);

        // Lista de nomes
        List<String> nomes = new ArrayList<>();
        nomes.add("Ale");
        nomes.add("Aline");
        nomes.add("Ana");
        nomes.add(1, "Maria"); // adicionou nome na posição 1
        System.out.println(nomes);

        // ForEach para nomes com até 3 caracteres
        for (String nome : nomes) {
            if (nome.length() <= 3) {
                System.out.println(nome);
            }
        }

        System.out.println("\n--- Alunos com mais de 25 anos ---\n");

        // Criando alunos
        Aluno al1 = new Aluno("Duda", "1201", 19);
        Aluno al2 = new Aluno("Ale", "12531", 18);
        Aluno al3 = new Aluno("José", "12381", 20);
        Aluno al4 = new Aluno("Katia", "16381", 37);

        // Lista de alunos
        List<Aluno> alunos0 = new ArrayList<>();
        alunos0.add(al1);
        alunos0.add(al2);
        alunos0.add(al3);
        alunos0.add(al4);

        // Exibindo alunos com idade > 25
        for (Aluno a : alunos0) {
            if (a.getIdade() > 25) {
                System.out.println(a);
            }
        }
    }
}
