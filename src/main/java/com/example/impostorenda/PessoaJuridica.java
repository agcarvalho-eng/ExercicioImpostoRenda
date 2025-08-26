package com.example.impostorenda;

/**
 * Implementa o cálculo de impostos para Pessoa Jurídica (regime Lucro Real).
 * Esta classe fornece a implementação para as etapas do algoritmo definidas na classe Pessoa.
 */
public class PessoaJuridica extends Pessoa {
    public static final double ALIQUOTA_IRPJ = 0.15;
    public static final double ALIQUOTA_CSLL = 0.09;
    public static final double ALIQUOTA_ICMS = 0.05;
    public static final double LIMITE_COBRANCA_IR_MENSAL = 20000.0;
    public static final double ALIQUOTA_ADICIONAL_IR = 0.10;

    private double lucro;
    private double faturamentoProdutos;

    public PessoaJuridica(String nome, double lucro, double faturamentoProdutos) {
        setNome(nome);
        this.lucro = lucro;
        this.faturamentoProdutos = faturamentoProdutos;
    }

    @Override
    protected double calcularIR() {
        double irBase = this.lucro * ALIQUOTA_IRPJ;
        double adicional = 0;

        // O adicional é calculado sobre a parcela do lucro que excede 20.000 *por mês*.
        // Para um cálculo anual, o limite seria 240.000.
        // Vamos assumir que o lucro informado é mensal para aplicar a regra.
        if (this.lucro > LIMITE_COBRANCA_IR_MENSAL) {
            double lucroExcedente = this.lucro - LIMITE_COBRANCA_IR_MENSAL;
            adicional = lucroExcedente * ALIQUOTA_ADICIONAL_IR;
        }
        return irBase + adicional;
    }

    @Override
    protected double calcularContribuicaoSocial() {
        // Para PJ, a contribuição social é a CSLL.
        return this.lucro * ALIQUOTA_CSLL;
    }

    @Override
    protected double calcularOutrosImpostos() {
        // Para PJ, considera-se o ICMS como "outros impostos".
        return this.faturamentoProdutos * ALIQUOTA_ICMS;
    }
}
