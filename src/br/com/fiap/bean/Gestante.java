package br.com.fiap.bean;

import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;

public class Gestante {
    //Criando atributos
    String nome;
    LocalDate dataDaGestacao;

    //Criando construtores
    public Gestante() {}
    public Gestante(String nome, LocalDate dataDaGestacao) {
        this.nome = nome;
        setDataDaGestacao(dataDaGestacao);
    }

    //Criando os getters e setters
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataDaGestacao() {
        return dataDaGestacao;
    }
    public void setDataDaGestacao(LocalDate dataDaGestacao) {
        try {
            LocalDate dataAtual = LocalDate.now();
            LocalDate noveMesesAtras = LocalDate.now().minusMonths(9);
            if (!dataDaGestacao.isBefore(noveMesesAtras) && !dataDaGestacao.isAfter(dataAtual)) {
                this.dataDaGestacao = dataDaGestacao;
            } else {
                throw new Exception("ERRO: Data de gestação fora do período permitido");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
            System.exit(0);
        }
    }

    //Criando metodo de tempo de gestação
    public int tempoDeGestacao(){
        LocalDate dataAtual = LocalDate.now(); //setando a data atual
        Period dataFinal = Period.between(dataDaGestacao, dataAtual); //Fazendo a diferença entre o mês da gestação e o mês atual
        return dataFinal.getMonths(); //Retorno do valor inteiro do periodo de gestão com getMonths().
    }
}
