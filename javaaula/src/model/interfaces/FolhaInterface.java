package model.interfaces;

public interface FolhaInterface {
    double calcularSalario();
    String gerarContraCheque();
    void aplicarAumento(double percentual);
}