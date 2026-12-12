import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if(args.length<2) {
            System.err.println("Eroare critica");
            System.exit(1);
        }
        String folder_intrare = args[0];
        int P = Integer.parseInt(args[1]);
        String cale_orders = folder_intrare + "/orders.txt";
        String cale_orders_products = folder_intrare + "/order_products.txt";
        List<String> lista_orders = null;
        try {
            lista_orders = Files.readAllLines(Path.of(cale_orders));
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
        
        int N = lista_orders.size();
        Context context = new Context(P);
        context.porneste_iesirile("orders_out.txt", "order_products_out.txt");
        Thread[] Nivel1 = new Thread[P];
        Thread[] Nivel2 = new Thread[P];
        Thread[] Nivel3 = new Thread[P];

        for (int t=0; t<P; t++) {
            int start =(int) Math.ceil(t * (double) N/P);
            int end = Math.min ((int) Math.ceil((t+1) * (double) N/P), N);
            AgentC agent1 = new AgentC(t, start, end, lista_orders, cale_orders_products, context);
            Nivel1[t] = new Thread(agent1);
            Nivel1[t].start();
        }

        for (int t=0; t<P; t++) {
            AgentD agent2 = new AgentD(t, context);
            Nivel2[t] = new Thread(agent2);
            Nivel2[t].start();
        }

        for (int t=0; t<P; t++) {
            Livrare agent3 = new Livrare(t, context);
            Nivel3[t] = new Thread(agent3);
            Nivel3[t].start();
        }

        for(int t = 0; t<P;t++) {
            try {
                Nivel1[t].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for(int t = 0; t<P;t++) {
            try {
                Nivel2[t].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for(int t = 0; t<P;t++) {
            try {
                Nivel3[t].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        context.inchide_fisiere_de_iesire();
        Rapoarte rapoarte = new Rapoarte(context, P);
        rapoarte.Statistici("stats_out.txt");
        rapoarte.Raport("raport_out.txt");
    }
}