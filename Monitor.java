package gestionebanca;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

public class Monitor {
    private int saldo;
    private Vector<String> movimenti;

    // imposto il saldo iniziale e creo lo storico dei movimenti
    public Monitor(int saldoIniziale) {
        saldo = saldoIniziale;
        movimenti = new Vector<String>();
        movimenti.add("Saldo iniziale: " + saldo + " euro");
    }

    // aggiungo denaro al conto
    public synchronized void deposito(int somma, String cliente) {
        saldo = saldo + somma;
        String movimento = cliente + " ha depositato " + somma + " euro. Saldo: " + saldo;
        movimenti.add(movimento);
        System.out.println(movimento);
    }

    // tolgo denaro solo se il saldo è sufficiente
    public synchronized void prelievo(int somma, String cliente) {
        if (saldo >= somma) {
            saldo = saldo - somma;
            String movimento = cliente + " ha prelevato " + somma + " euro. Saldo: " + saldo;
            movimenti.add(movimento);
            System.out.println(movimento);
        } else {
            String movimento = cliente + " non ha potuto prelevare " + somma + " euro: saldo insufficiente";
            movimenti.add(movimento);
            System.out.println(movimento);
        }
    }

    // restituisco il saldo attuale
    public synchronized int getSaldo() {
        return saldo;
    }

    // scrivo tutti i movimenti in un file di testo
    public synchronized void stampaMovimenti(String nomeFile) {
        try {
            BufferedWriter scrittore = new BufferedWriter(new FileWriter(nomeFile));
            for (String movimento : movimenti) {
                scrittore.write(movimento);
                scrittore.newLine();
            }
            scrittore.close();
            System.out.println("Storico salvato nel file " + nomeFile);
        } catch (IOException e) {
            System.out.println("Errore nel salvataggio dei movimenti");
        }
    }
}
