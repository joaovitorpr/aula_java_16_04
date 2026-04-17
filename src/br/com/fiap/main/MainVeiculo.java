package br.com.fiap.main;

import br.com.fiap.bean.Veiculo;

import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainVeiculo {
    public static void main(String[] args) {
        Veiculo veiculo1;
        String modelo, aux;
        LocalDate data;
        double valor;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            modelo = JOptionPane.showInputDialog("Qual o modelo do veiculo: ");
            aux = JOptionPane.showInputDialog("Informe a data de compra do veiculo(Exemplo: 10/02/2026) ");
            data = LocalDate.parse(aux, dtf);
            aux = JOptionPane.showInputDialog("Digite o valor da compra do carro: ");
            valor = Double.parseDouble(aux);
            veiculo1 = new Veiculo(modelo, data, valor);
            JOptionPane.showMessageDialog(null, String.format("Modelo do veiculo: %s\nIdade: %d \nValor atual do veiculo: %.2f",veiculo1.getModelo(),veiculo1.calcularIdadeVeiculo(),veiculo1.calcularValorAtual()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

    }
}
