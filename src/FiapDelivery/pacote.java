package FiapDelivery;
public class pacote {
    private String cod;
    private double p;
    private String s;
 
    public pacote(String cod, double p, String s) {
        this.cod = cod;
        this.p = p;
        this.s = s;
    }
 
    public String getCod() {
        return cod;
    }
 
    public void muda(String x) {
        this.s = x;
    }
    
    public double getP() {
        return p;
    }
 
    public String getS() {
        return s;
    }
}