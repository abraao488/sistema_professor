package model;

import java.util.ArrayList;
import java.util.List;

public class Coordenador extends Professor {
    private String cursoCoordenado;
    private List<Disciplina> disciplinasCoordenadas;

    public Coordenador(String nome, String email, String especialidade, double salario, String cursoCoordenado) {
        super(nome, email, especialidade, salario);
        this.cursoCoordenado = cursoCoordenado;
        this.disciplinasCoordenadas = new ArrayList<>();
    }

    // Getters e Setters
    public String getCursoCoordenado() {
        return cursoCoordenado;
    }

    public void setCursoCoordenado(String cursoCoordenado) {
        this.cursoCoordenado = cursoCoordenado;
    }

    public List<Disciplina> getDisciplinasCoordenadas() {
        return disciplinasCoordenadas;
    }

    public void adicionarDisciplinaCoordenada(Disciplina disciplina) {
        if (!disciplinasCoordenadas.contains(disciplina)) {
            disciplinasCoordenadas.add(disciplina);
        }
    }

    @Override
    public String getTipo() {
        return "Coordenador";
    }

    @Override
    public String toString() {
        return "Coordenador: " + getNome() + " | Curso: " + cursoCoordenado + " | Disciplinas Coordenadas: " + disciplinasCoordenadas.size();
    }
}