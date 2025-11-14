package controller;



import model.Professor;
import service.ProfessorService;
import java.util.List;

public class ProfessorController {
    private ProfessorService professorService;

    public ProfessorController() {
        this.professorService = new ProfessorService();
    }

    // Use apenas UM método de cadastro no controller também
    public void cadastrarProfessor(Professor professor) {
        professorService.cadastrarProfessor(professor);
    }

    // Método alternativo para cadastro por parâmetros
    public void cadastrarProfessor(String nome, String email, String especialidade, double salario) {
        Professor professor = new Professor(nome, email, especialidade, salario);
        professorService.cadastrarProfessor(professor);
    }

    public List<Professor> listarProfessores() {
        return professorService.listarProfessores();
    }

    public void atualizarProfessor(String nome, String novoNome, String novaEspecialidade, double novoSalario) {
        professorService.atualizarProfessor(nome, novoNome, novaEspecialidade, novoSalario);
    }

    public void deletarProfessor(String nome) {
        professorService.deletarProfessor(nome);
    }

    public Professor buscarProfessor(String nome) {
        return professorService.buscarProfessorPorNome(nome);
    }

    public void exibirTodosProfessores() {
        List<Professor> professores = listarProfessores();
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
        } else {
            System.out.println("\n=== LISTA DE PROFESSORES ===");
            for (int i = 0; i < professores.size(); i++) {
                System.out.println((i + 1) + ". " + professores.get(i));
            }
        }
    }
}