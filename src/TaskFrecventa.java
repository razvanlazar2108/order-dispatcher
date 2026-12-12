import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.RecursiveTask;

public  class TaskFrecventa extends RecursiveTask<Map<String, Integer>> {
    int PRAG = 100;
    List<String> prod;
    int start;
    int end;

    public TaskFrecventa(List<String> prd, int start, int end) {
        this.prod = prd;
        this.start = start;
        this.end = end;
    }

    public Map<String, Integer> compute(){
        if(end-start <= PRAG) {
            HashMap<String, Integer> map_loc = new HashMap<String, Integer>();
            for(int tt = start; tt<end; tt++) {
                String p = prod.get(tt);
                int frc_vech = map_loc.getOrDefault(p, 0);
                map_loc.put(p, frc_vech + 1);
            }
            return map_loc;
        } else {
            int mijloc = (start+end) / 2;
            TaskFrecventa task_la_stg = new TaskFrecventa(prod, start, mijloc);
            TaskFrecventa task_la_drp = new TaskFrecventa(prod, mijloc, end);
            task_la_stg.fork();
            Map<String, Integer> map_la_drp = task_la_drp.compute();
            Map<String, Integer> map_la_stg = task_la_stg.join();
            

            for(Map.Entry<String, Integer> intr: map_la_drp.entrySet()) {
                String k = intr.getKey();
                int val = intr.getValue();
                int frec = map_la_stg.getOrDefault(k, 0);
                map_la_stg.put(k, frec + val);

            }
            return map_la_stg;
        }

    }

} 