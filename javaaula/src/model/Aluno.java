package model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa {
    private String matricula;
    private List<Disciplina> disciplinas;

    public Aluno(String nome, String email, String matricula) {
        super(nome, email);
        this.matricula = matricula;
        this.disciplinas = new ArrayList<>();
    }

    // Getters e Setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    public void matricular(Disciplina disciplina) {
        if (!disciplinas.contains(disciplina)) {
            disciplinas.add(disciplina);
        }
    }

    public void trancar(Disciplina disciplina) {
        disciplinas.remove(disciplina);
    }

    @Override
    public String getTipo() {
        return "Aluno";
    }

    @Override
    public String toString() {
        return "Aluno: " + getNome() + " | Matrícula: " + matricula + " | Disciplinas: " + disciplinas.size();
    }
}