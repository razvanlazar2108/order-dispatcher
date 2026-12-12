public class AgentD implements  Runnable{
    int t;
    Context context;

    public AgentD(int t, Context context) {
        this.t = t;
        this.context = context;
    }

    public void run() {
        while (true) { 
            Bilet b = context.coada.ia_bilet();
            if(b == null) {
                break;
            }

            context.scrie_produs(b.id_comanda, b.id_produs);
            context.rampa.pune_produs();
            context.adauga_Produs_Stat(b.tip, b.id_produs);
            b.comanda.marcheaza_Produs_Expediat();
        }
    }

}