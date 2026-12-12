import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class AgentC implements Runnable{

    int t;
    int start;
    int end;
    List<String> lista_oders;
    String cale_oders_products;
    Context context;
    Map<String, Comanda> comenzi_valide;

    public AgentC(int t, int start, int end, List<String> lista_oders, String cale_oders_products, Context context) {
        this.t = t;
        this.start = start;
        this.end = end;
        this.lista_oders = lista_oders;
        this.cale_oders_products = cale_oders_products;
        this.context = context;
        this.comenzi_valide = new HashMap <String, Comanda>();

    }

    public void run() {
        for(int tt=start; tt<end; tt++) {
            String linie = lista_oders.get(tt);
            if(linie.trim().isEmpty()) continue;
            String[] parti = linie.split(",");
            String id_com = parti[0];
            int numar_produse = Integer.parseInt(parti[1]);
            String tip = parti[2];

            if(numar_produse > 0) {
                Comanda cmd = new Comanda(id_com, numar_produse, tip);
                comenzi_valide.put(id_com, cmd);
            }
        }
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(cale_oders_products))) {
            String linie;
            while((linie = bufferedReader.readLine()) != null) {
                if(linie.trim().isEmpty()) continue;
                String[] parti = linie.split(",");
                String id_comanda = parti[0];
                String id_produs = parti[1];

                if(comenzi_valide.containsKey(id_comanda)) {
                    comenzi_valide.get(id_comanda).adauga_Produs(id_produs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        String[] valuri = {"EXPRESS", "STANDARD", "ECONOMY"};

        try {
            for(String val: valuri) {
                if(t == 0) {
                    context.rampa.incepe_val_nou(val);
                }
            
                try {
                    context.bariera.await();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            
                

                for (Comanda cmd: comenzi_valide.values()) {
                    
                    if(cmd.tip.equals(val)) {
                        for(String produs : cmd.produse) {
                            Bilet bilet = new Bilet(cmd.id, produs, cmd.tip, cmd);
                            context.coada.adauga_bilet(bilet);
                        }
                    }                
                }

                for (Comanda cmd: comenzi_valide.values()) {
                    if(cmd.tip.equals(val)) {
                        cmd.asteapta_Finalizare();
                        context.scrie_comanda(cmd.id, cmd.numar_de_produse);
                        context.adauga_Comanda_Stat(cmd.tip);
                    }
                }

                try {
                    context.bariera.await();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            

                if(t == 0) {
                    context.rampa.inchide_val_curent();
                    if(val.equals("ECONOMY")) {
                        context.coada.inchide_coada();
                        context.rampa.inchide_prog();
                    }
                }
                try {
                    context.bariera.await();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
            }   
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
    }

}