public class Rampa{
    int CAPACITATE = 20;
    int prod_pe_ramp;
    boolean val_inc;
    boolean prog_term;
    String tip_v_cur;

    public synchronized  void pune_produs () {
        while(prod_pe_ramp == CAPACITATE) {
            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        prod_pe_ramp = prod_pe_ramp + 1;
        notifyAll();
    }

    public synchronized String ia_lot() {
        while(prod_pe_ramp < 10 && val_inc == false && prog_term == false) {
            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if(prod_pe_ramp >= 10) {
            prod_pe_ramp = prod_pe_ramp - 10;
            notifyAll();
            return tip_v_cur;
        } else if(val_inc && prod_pe_ramp > 0) {
            prod_pe_ramp = 0;
            notifyAll();
            return tip_v_cur;
        } else if(prog_term) {
            return null;
        } else {
            return "";
        }
    }

    public synchronized  void incepe_val_nou(String tip) {
        tip_v_cur = tip;
        val_inc = false;
        notifyAll();
    }

    public synchronized  void inchide_val_curent() {
        val_inc = true;
        notifyAll();
        while(prod_pe_ramp > 0) {
            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void inchide_prog() {
        prog_term = true;
        notifyAll();
    }
}