import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ForkJoinPool;


public class Rapoarte {
    Context context;
    int P;

    public Rapoarte(Context context, int P) {
        this.context = context;
        this.P = P;
    }

    public void Statistici(String cale) {
        try {
            BufferedWriter scr = new BufferedWriter(new FileWriter(cale));
            String[] val = {"EXPRESS", "STANDARD", "ECONOMY"};

            for(int i=0; i<=2;i++) {
                String v = val[i];
                int nr_com = context.comenzi[i];
                int nr_pro = context.produse[i];
                int nr_cur = context.curse[i];
                scr.write(v + "," + nr_com + "," + nr_pro + "," + nr_cur + "\n");

            }

            scr.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public void Raport(String cale) {
        ForkJoinPool pool = new ForkJoinPool(P);
        ArrayList<String> list = new ArrayList<String> (context.produse_Expediate);
        TaskFrecventa t= new TaskFrecventa(list, 0, list.size());

        Map<String, Integer> map_frc = pool.invoke(t);
        pool.shutdown();

        List<Map.Entry<String, Integer>> list_p = new ArrayList<>(map_frc.entrySet());


        list_p.sort(  (s1, s2) -> {
            if(!s1.getValue().equals(s2.getValue())) {
                return s2.getValue() - s1.getValue();
            }
            return s1.getKey().compareTo(s2.getKey());
        });
        try {
            BufferedWriter scr = new BufferedWriter(new FileWriter(cale));
        
            int limita = Math.min(5, list_p.size());
            for (int ii=0; ii<limita; ii++) {
                Map.Entry<String, Integer> per = list_p.get(ii);
                scr.write(per.getKey() + "," + per.getValue() + "\n");
            }

            scr.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
}