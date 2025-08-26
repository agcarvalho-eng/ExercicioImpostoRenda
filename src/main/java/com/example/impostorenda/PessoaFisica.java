package com.example.impostorenda;

/**
 * Implementa o cálculo de impostos para Pessoa Física.
 * Esta classe fornece a implementação para as etapas do algoritmo definidas na classe Pessoa.
 */
public class PessoaFisica extends Pessoa {
    // Alíquotas e faixas simplificadas para o exemplo
    public static final double ALIQUOTA_IRPF = 0.275;
    public static final double PARCELA_A_DEDUZIR = 869.36;

    private double totalRendimentos;
    private double deducaoSaude;
    private double deducaoEducacao;
    private double contribuicaoPrevidencia;

    public PessoaFisica(String nome, double totalRendimentos, double deducaoSaude, double deducaoEducacao, double contribuicaoPrevidencia) {
        setNome(nome);
        this.totalRendimentos = totalRendimentos;
        this.deducaoSaude = deducaoSaude;
        this.deducaoEducacao = deducaoEducacao;
        this.contribuicaoPrevidencia = contribuicaoPrevidencia;
    }

    @Override
    protected double calcularIR() {
        double baseDeCalculo = totalRendimentos - deducaoSaude - deducaoEducacao - contribuicaoPrevidencia;
        if (baseDeCalculo <= 0) {
            return 0.0;
        }
        double impostoDevido = (baseDeCalculo * ALIQUOTA_IRPF) - PARCELA_A_DEDUZIR;
        return Math.max(impostoDevido, 0.0);
    }

    @Override
    protected double calcularContribuicaoSocial() {
        // Para PF, a contribuição social principal já está na previdência.
        // Para este exemplo, vamos considerar que é o valor pago.
        return this.contribuicaoPrevidencia;
    }

    @Override
    protected double calcularOutrosImpostos() {
        // Para este exemplo simplificado, não há outros impostos para PF.
        return 0.0;
    }
}