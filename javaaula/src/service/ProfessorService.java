package service;

import model.Professor;
import java.util.ArrayList;
import java.util.List;

public class ProfessorService {
    private List<Professor> professores;

    public ProfessorService() {
        this.professores = new ArrayList<>();
    }

    // Mantenha apenas UM método cadastrarProfessor
    public void cadastrarProfessor(Professor professor) {
        if (professor == null) {
            System.out.println("Erro: Professor não pode ser nulo!");
            return;
        }

        // Verificar se já existe professor com mesmo nome
        for (Professor p : professores) {
            if (p.getNome().equalsIgnoreCase(professor.getNome())) {
                System.out.println("Erro: Já existe um professor com este nome!");
                return;
            }
        }

        professores.add(professor);
        System.out.println("Professor cadastrado com sucesso!");
    }

    // Método alternativo se quiser cadastrar por parâmetros individuais
    public void cadastrarProfessor(String nome, String email, String especialidade, double salario) {
        Professor professor = new Professor(nome, email, especialidade, salario);
        cadastrarProfessor(professor); // Chama o método principal
    }

    public List<Professor> listarProfessores() {
        return new ArrayList<>(professores);
    }

    public void atualizarProfessor(String nome, String novoNome, String novaEspecialidade, double novoSalario) {
        for (Professor professor : professores) {
            if (professor.getNome().equalsIgnoreCase(nome)) {
                professor.setNome(novoNome);
                professor.setEspecialidade(novaEspecialidade);
                professor.setSalario(novoSalario);
                System.out.println("Professor atualizado com sucesso!");
                return;
            }
        }
        System.out.println("Professor não encontrado!");
    }

    public void deletarProfessor(String nome) {
        for (int i = 0; i < professores.size(); i++) {
            if (professores.get(i).getNome().equalsIgnoreCase(nome)) {
                professores.remove(i);
                System.out.println("Professor deletado com sucesso!");
                return;
            }
        }
        System.out.println("Professor não encontrado!");
    }

    public Professor buscarProfessorPorNome(String nome) {
        for (Professor professor : professores) {
            if (professor.getNome().equalsIgnoreCase(nome)) {
                return professor;
            }
        }
        return null;
    }

    public boolean professorExiste(String nome) {
        return buscarProfessorPorNome(nome) != null;
    }
}