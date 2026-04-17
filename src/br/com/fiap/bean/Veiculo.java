package br.com.fiap.bean;

import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;

public class Veiculo {
    //Criando atributos
    private String modelo;
    private LocalDate dataCompra;
    private double valorCompra;

    //Criando construtores
    public Veiculo() {
    }
    public Veiculo(String modelo, LocalDate dataCompra, double valorCompra) {
        this.modelo = modelo;
        this.dataCompra = dataCompra;
        this.valorCompra = valorCompra;
    }

    //Criando getters e setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDate getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(LocalDate dataCompra) {
        this.dataCompra = dataCompra;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    //Criando métodos
    public int calcularIdadeVeiculo (){
        LocalDate dataAtual = LocalDate.now();
        Period idadeDoVeiculo = Period.between(dataAtual, dataCompra);
        return idadeDoVeiculo.getYears();
    }
    public double calcularValorAtual (){
        if (calcularIdadeVeiculo() > 9) {
            JOptionPane.showMessageDialog(null,"ERRO: não foi possivel realizar o programa, idade ultrapassa o padrão permitido");
            System.exit(0);
        } else {
            double porcentagem = calcularIdadeVeiculo() * (calcularIdadeVeiculo() * 0.10);
            return valorCompra - porcentagem;
        }
        return 0;
    }
}
