import java.util.LinkedList;



public class CoadaSarcini {
    LinkedList<Bilet> coada;
    boolean inchis;

    public CoadaSarcini(){
        coada = new LinkedList<Bilet>();
        inchis = false;
    }

    public synchronized  void adauga_bilet(Bilet bilet) {
        coada.add(bilet);
        notifyAll();
    }

    public synchronized Bilet  ia_bilet() {
        while(inchis != true && coada.size() == 0) {
            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if(inchis == true && coada.size() == 0) {
            return null;
        } else {
            return coada.removeFirst();
        }

    }

    public synchronized void inchide_coada() {
        inchis = true;
        notifyAll();
    }
}