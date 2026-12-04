package gestionebanca;

public class GestioneBanca {
    public static void main(String[] args) {
        // creo i due conti correnti con un saldo iniziale di 500 euro
        System.out.println("Apertura banca");
        Conto conto1 = new Conto(500, "movimenti_conto1.txt");
        Conto conto2 = new Conto(500, "movimenti_conto2.txt");

        // prima i tre clienti che condividono il primo conto
        Cliente c1 = new Cliente("Sara", conto1);
        Cliente c2 = new Cliente("Sofia", conto1);
        Cliente c3 = new Cliente("Giulia", conto1);

        // poi i due clienti che condividono il secondo conto
        Cliente c4 = new Cliente("Luca", conto2);
        Cliente c5 = new Cliente("Anna", conto2);

        // avvio tutti i thread
        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        // aspetto che tutti i clienti abbiano finito
        try {
            c1.join();
            c2.join();
            c3.join();
            c4.join();
            c5.join();
        } catch (InterruptedException e) {
            System.out.println("Errore durante l'attesa dei correntisti");
            Thread.currentThread().interrupt();
        }

        // mostro i saldi finali e salvo lo storico dei due conti
        System.out.println("\nSaldo finale conto 1: " + conto1.getSaldo() + " euro");
        System.out.println("Saldo finale conto 2: " + conto2.getSaldo() + " euro");
        conto1.stampaMovimenti();
        conto2.stampaMovimenti();
        System.out.println("\nChiusura banca");
    }
}
