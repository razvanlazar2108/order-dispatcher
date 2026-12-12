public class Bilet {
    String id_comanda;
    String id_produs;
    String tip;
    Comanda comanda;

    public Bilet(String id_comanda, String id_produs, String tip, Comanda comanda) {
        this.id_comanda = id_comanda;
        this.id_produs = id_produs;
        this.tip = tip;
        this.comanda = comanda;
    }
}