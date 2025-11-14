package enums;

import model.Aluno;
import model.Disciplina;

import java.util.HashMap;
import java.util.Map;

public class Classificacao {
    private Aluno aluno;
    private Disciplina disciplina;
    private Map<String, Double> notas;

    public Classificacao(Aluno aluno, Disciplina disciplina) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.notas = new HashMap<>();
    }

    public void adicionarNota(String atividade, double nota) {
        notas.put(atividade, nota);
    }

    public double calcularMedia() {
        if (notas.isEmpty()) return 0.0;

        double soma = 0;
        for (double nota : notas.values()) {
            soma += nota;
        }
        return soma / notas.size();
    }

    public String getStatus() {
        double media = calcularMedia();
        if (media >= 7.0) return "Aprovado";
        else if (media >= 5.0) return "Recuperação";
        else return "Reprovado";
    }

    // Getters
    public Aluno getAluno() { return aluno; }
    public Disciplina getDisciplina() { return disciplina; }
    public Map<String, Double> getNotas() { return notas; }

    @Override
    public String toString() {
        return "Classificação - Aluno: " + aluno.getNome() + " | Disciplina: " + disciplina.getNome() +
                " | Média: " + String.format("%.2f", calcularMedia()) + " | Status: " + getStatus();
    }
}