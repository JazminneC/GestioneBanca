package gestionebanca;

public class Conto {
    private Monitor monitor;
    private String nomeFile;

    // ogni conto ha il proprio Monitor, condiviso dai suoi correntisti
    public Conto(int saldoIniziale, String nomeFile) {
        monitor = new Monitor(saldoIniziale);
        this.nomeFile = nomeFile;
    }

    public void deposito(int somma, String cliente) {
        monitor.deposito(somma, cliente);
    }

    public void prelievo(int somma, String cliente) {
        monitor.prelievo(somma, cliente);
    }

    public int getSaldo() {
        return monitor.getSaldo();
    }

    // salva i movimenti nel file indicato
    public void stampaMovimenti() {
        monitor.stampaMovimenti(nomeFile);
    }
}
