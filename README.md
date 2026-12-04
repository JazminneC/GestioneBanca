GestioneBanca

Descrizione
Questo progetto simula una piccola banca con due conti correnti condivisi da più correntisti. Ogni correntista
è un thread e svolge cinque operazioni scelte casualmente tra deposito e prelievo. Anche la somma viene scelta 
in modo casuale. Il primo conto è condiviso da Sara, Sofia e Giulia. Il secondo conto è condiviso da Luca 
e Anna. Entrambi i conti partono da un saldo di 500 euro.

Classi usate
- GestioneBanca: crea i conti e i cinque correntisti, avvia i thread e aspetta che terminino.
- Conto: rappresenta il conto corrente e richiama i metodi del Monitor.
- Cliente: rappresenta un correntista ed estende la classe Thread.
- Monitor: contiene il saldo, esegue le operazioni e salva lo storico dei movimenti.

Sincronizzazione
Il progetto è stato sviluppato in due rami per confrontare le due situazioni:
- main: versione senza sincronizzazione dei metodi del Monitor.
- sincronizzato: versione con i metodi del Monitor dichiarati `synchronized`, in modo da proteggere il saldo
  condiviso.
La sincronizzazione è realizzata con la classe Monitor e non vengono utilizzati semafori.

Fonti e riferimenti
Per realizzare questo progetto ho seguito gli argomenti affrontati durante le lezioni in classe, soprattutto
quelli relativi ai thread, alla classe Thread, al metodo join(), alla sincronizzazione e alla mutua esclusione.
Come punto di partenza ho utilizzato anche il progetto GestioneBanca fornito dalla docente, modificandolo e 
aggiungendo le parti richieste dalla consegna. Per alcuni dubbi sulla programmazione Java ho consultato la 
documentazione disponibile e fornita su moodle; ho utilizzato anche chatgpt come supporto per comprendere alcuni 
passaggi, risolvere alcuni errori e organizzare il progetto, successivamente ho adattato il codice e ne ho 
controllato il funzionamento.
