package br.com.fiapride.main;

// Importamos as classes para que o sistema as reconheça
import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.Monitor;

public class SistemaPrincipal {

    public static void main(String[] args) {
        // ===== PASSAGEIRO (exemplo guiado) =====

        // INSTANCIAÇÃO
        // O comando 'new' aloca memória para um novo objeto.
        // Criando o primeiro passageiro (Objeto 1)
        Passageiro passageiro1 = new Passageiro("Ana Silva", "222");
        System.out.println("Recarga passageiro 1");
        passageiro1.adicionarSaldo(50.0);

        // Criando o segundo passageiro (Objeto 2)
        Passageiro passageiro2 = new Passageiro("Carlos Souza", "333");
        System.out.println("Recarga passageiro 2");
        passageiro2.adicionarSaldo(12.5);

        System.out.println("--- Sistema FiapRide ---");
        System.out.println("Passageiro: " + passageiro1.nome + " | Saldo: R$ " + passageiro1.saldo + " | CPF: " + passageiro1.cpf);
        System.out.println("Passageiro: " + passageiro2.nome + " | Saldo: R$ " + passageiro2.saldo + " | CPF: " + passageiro2.cpf);

        System.out.println("Pagando viagem do passageiro 1");
        passageiro1.pagarViagem(20);
        System.out.println("Pagando viagem do passageiro 2");
        passageiro2.pagarViagem(20); // saldo insuficiente: a regra vai barrar

        // ===== MONITOR (desafio - meu objeto) =====
        System.out.println("\n--- Meu Objeto: Monitor ---");
        Monitor meuMonitor = new Monitor("Preto", "Plástico", 24);
        meuMonitor.ajustarBrilho(70);   // inválido: monitor desligado
        meuMonitor.ligar();              // válido
        meuMonitor.ajustarBrilho(70);   // válido
        meuMonitor.ajustarBrilho(150);  // inválido: fora de 0-100
    }
}