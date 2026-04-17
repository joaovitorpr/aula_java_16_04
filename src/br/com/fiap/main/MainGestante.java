package br.com.fiap.main;

import br.com.fiap.bean.Gestante;

import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainGestante {
    public static void main(String[] args) {
        Gestante gestante1;
        String aux, nome;
        LocalDate data;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            nome = JOptionPane.showInputDialog("Informe seu nome: ");
            aux = JOptionPane.showInputDialog("Insira a data do inicio de sua gestação(Exemplo: 10/02/2026)");
            data = LocalDate.parse(aux, dtf); // vai falar para o código que essa informação deverá seguir o formato imformado pela isentação format

            gestante1 = new Gestante(nome, data);
            JOptionPane.showMessageDialog(null,String.format("Data de gestação EUA: %s", gestante1.getDataDaGestacao()));
            JOptionPane.showMessageDialog(null, String.format("Nome: %s\nData da gestação: %s\nTempo de gestação: %s meses",gestante1.getNome(), gestante1.getDataDaGestacao().format(dtf),gestante1.tempoDeGestacao()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
}
