import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CyclicBarrier;


public class Context{
    int P;

    
    BufferedWriter writerOrders;
    BufferedWriter writerProducts;
    Object lockOrders;
    Object lockProducts;
    CoadaSarcini coada;
    Rampa rampa;
    CyclicBarrier bariera;

    int[] comenzi;
    int[] produse;
    int[] curse;
    Object lockStats;
    List<String> produse_Expediate;

    public Context(int P) {
        this.P = P;
        this.lockOrders = new Object();
        this.lockProducts = new Object();
        this.lockStats = new Object();
        this.coada = new CoadaSarcini();
        this.rampa = new Rampa();
        this.bariera = new CyclicBarrier(P);
        this.comenzi = new int[3];
        this.produse = new int[3];
        this.curse = new int[3];
        this.produse_Expediate = Collections.synchronizedList(new ArrayList<>());

    }

    public void porneste_iesirile(String fisier_comenzi, String fisier_produse) {

        try {
            writerOrders = new BufferedWriter(new FileWriter(fisier_comenzi));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            writerProducts = new BufferedWriter(new FileWriter(fisier_produse));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void inchide_fisiere_de_iesire() {
        if(writerOrders != null) {
            try {
                writerOrders.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if(writerProducts != null) {
            try {
                writerProducts.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void scrie_comanda(String id_comanda, int nr_prod) {
        synchronized (lockOrders) {
            try {
                writerOrders.write(id_comanda + "," + nr_prod + ",shipped\n");
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            try {
                writerOrders.flush();
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        }
    }

    public void scrie_produs(String id_comanda, String id_prod) {
        synchronized (lockProducts) {
            try {
                writerProducts.write(id_comanda + "," + id_prod + ",shipped\n");
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            try {
                writerProducts.flush();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int getIndex(String tip) {
        if(tip.equals("EXPRESS")) {
            return 0;
        }
        if(tip.equals("STANDARD")) {
            return 1;
        }
        if(tip.equals("ECONOMY")) {
            return 2;
        }
        return -1;
    }

    public void adauga_Comanda_Stat(String tip) {
        synchronized (lockStats) {
            comenzi[getIndex(tip)]++;
        }
    }

    public void adauga_Produs_Stat(String tip, String id_prod) {
        synchronized (lockStats) {
            produse[getIndex(tip)]++;
            produse_Expediate.add(id_prod);
        }
    }

    public void adauga_Cursa_Stat(String tip) {
        synchronized (lockStats) {
            curse[getIndex(tip)]++;
        }
    }

}