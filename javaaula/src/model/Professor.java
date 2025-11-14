package model;

public class Professor extends Pessoa {
    private String especialidade;
    private double salario;

    public Professor(String nome, String email, String especialidade, double salario) {
        super(nome, email);
        this.especialidade = especialidade;
        this.salario = salario;
    }

    // Getters e Setters
    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String getTipo() {
        return "Professor";
    }

    @Override
    public String toString() {
        return "Professor: " + getNome() + " | Especialidade: " + especialidade + " | Salário: R$ " + salario;
    }
}