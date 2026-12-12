import java.util.ArrayList;

public class Comanda{
    String id;
    int numar_de_produse;
    String tip;
    ArrayList<String> produse;
    int produse_ramase;

    public Comanda(String id, int numar_de_produse, String tip) {
        this.id = id;
        this.numar_de_produse = numar_de_produse;
        this.tip = tip;
        this.produse = new ArrayList<>();
        this.produse_ramase = numar_de_produse;
    }

    public void adauga_Produs(String id) {
        this.produse.add(id);
    }

    public synchronized void marcheaza_Produs_Expediat() {
        produse_ramase = produse_ramase - 1;
        if(produse_ramase == 0) {
            notifyAll();
        }
    }

    public synchronized void asteapta_Finalizare() {
        while(produse_ramase > 0) {
            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}