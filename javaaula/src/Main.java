import controller.ProfessorController;
import enums.Classificacao;
import model.Aluno;
import model.Disciplina;
import model.Professor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Professor;
import controller.ProfessorController;
import java.util.Scanner;

public class Main {
    private static ProfessorController professorController = new ProfessorController();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Exemplo de uso CORRETO:
        cadastrarProfessor();
    }

    private static void cadastrarProfessor() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = sc.nextLine();
        System.out.print("Salário: ");
        double salario = sc.nextDouble();
        sc.nextLine();

        // Use o método que recebe parâmetros individuais
        professorController.cadastrarProfessor(nome, email, especialidade, salario);

        // Ou alternativamente, crie o objeto Professor primeiro:
        // Professor professor = new Professor(nome, email, especialidade, salario);
        // professorController.cadastrarProfessor(professor);
    }
}