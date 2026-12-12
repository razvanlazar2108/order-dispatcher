public class Livrare implements Runnable{
    int t;
    Context context;
    

    public Livrare(int t, Context context) {
        this.t = t;
        this.context = context;

    }

    public void run() {
        while (true) {
            String v = context.rampa.ia_lot();
            if(v == null) {
                break;
            }
            if(!v.isEmpty()) {
                context.adauga_Cursa_Stat(v);
            }
            

        }
    }
}