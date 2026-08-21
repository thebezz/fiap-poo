package br.com.fiapride.model;

public class Monitor {
    public String cor;
    public String material;
    public double polegadas;
    public int brilho;      // Novo atributo: 0 a 100
    public boolean ligado;  // Novo atributo: estado de energia

    // Construtor: o monitor nasce desligado e com brilho padrão
    public Monitor(String cor, String material, double polegadas) {
        this.cor = cor;
        this.material = material;
        this.polegadas = polegadas;
        this.brilho = 50;      // brilho de fábrica
        this.ligado = false;   // começa desligado
    }

    public void ligar() {
        // Regra de negócio: não faz sentido ligar algo que já está ligado
        if (this.ligado) {
            System.out.println("O monitor já está ligado.");
            return; // Interrompe a execução do método
        }
        this.ligado = true;
        System.out.println("Monitor ligado. Brilho atual: " + this.brilho + "%");
    }

    public void ajustarBrilho(int novoBrilho) {
        // Regra de negócio: só é possível ajustar com o monitor ligado
        if (!this.ligado) {
            System.out.println("Erro: ligue o monitor antes de ajustar o brilho.");
            return;
        }
        // Regra de negócio: o brilho precisa ficar entre 0 e 100
        if (novoBrilho < 0 || novoBrilho > 100) {
            System.out.println("Erro: o brilho deve ficar entre 0 e 100.");
            return;
        }
        this.brilho = novoBrilho;
        System.out.println("Brilho ajustado para " + this.brilho + "%.");
    }
}