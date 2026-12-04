package gestionebanca;

import java.util.Random;

public class Cliente extends Thread {
    private Conto conto;
    private int numeroOperazioni;

    // il cliente è un thread e viene collegato al suo conto
    public Cliente(String nome, Conto conto) {
        super(nome);
        this.conto = conto;
        numeroOperazioni = 5;
    }

    @Override
    public void run() {
        Random casuale = new Random();

        // faccio che ogni cliente esegue cinque operazioni casuali
        for (int i = 0; i < numeroOperazioni; i++) {
            int somma = (casuale.nextInt(9) + 1) * 10;

            if (casuale.nextBoolean()) {
                conto.deposito(somma, getName());
            } else {
                conto.prelievo(somma, getName());
            }
        }
    }
}
