package br.com.fiapride.model;

public class Passageiro {
    public String nome;
    public String cpf;      // Novo atributo
    public double saldo;

    // Construtor: o passageiro nasce com nome, cpf e saldo zerado
    public Passageiro(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.saldo = 0.00;
    }

    public void adicionarSaldo(double valor) {
        // Regra de negócio: o valor da recarga deve ser positivo
        if (valor <= 0) {
            System.out.println("Erro: o valor de recarga deve ser maior que zero.");
            return; // Interrompe a execução do método
        }
        this.saldo += valor;
        System.out.println("Recarga realizada. Novo saldo: R$" + this.saldo);
    }

    public void pagarViagem(double custo) {
        // Regra de negócio: o custo deve ser positivo
        if (custo <= 0) {
            System.out.println("Erro: o custo da viagem é inválido.");
            return;
        }
        // Regra de negócio: o saldo precisa ser suficiente
        if (this.saldo < custo) {
            System.out.println("Erro: saldo insuficiente para realizar a viagem.");
            return;
        }
        this.saldo -= custo;
        System.out.println("Viagem paga. Saldo restante: R$" + this.saldo);
    }
}