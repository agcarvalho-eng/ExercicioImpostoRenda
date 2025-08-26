package com.example.impostorenda;

import java.text.NumberFormat;
import java.util.Locale;

public class Principal {
    public static void main(String[] args) {
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        System.out.println("---- Cálculo dos Impostos para Pessoa Física ----");
        Pessoa pf = new PessoaFisica("Adriano da Silva", 5000.0, 500.0, 1000.0, 800.0);
        double totalImpostosPF = pf.calcularTotalImpostos(); // Chama o Template Method
        System.out.printf("Total de impostos para %s (PF): %s%n", pf.getNome(), currencyFormat.format(totalImpostosPF));
        System.out.println("-------------------------------------------------");

        System.out.println("\n---- Cálculo dos Impostos para Pessoa Jurídica ----");
        // Cenário com IR excedente: Lucro alto
        Pessoa pj = new PessoaJuridica("Inovação Serviços Tecnológicos Ltda", 200000.0, 50000.0);
        double totalImpostosPJ = pj.calcularTotalImpostos(); // Chama o mesmo Template Method
        System.out.printf("Total de impostos para %s (PJ): %s%n", pj.getNome(), currencyFormat.format(totalImpostosPJ));
        System.out.println("--------------------------------------------------");
    }
}
