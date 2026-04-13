package FiapDelivery;
public abstract class veiculo {
    private String pl;
    private double cap;
 
    public veiculo(String pl, double cap) {
        this.pl = pl;
        this.cap = cap;
    }
 
    public String getPl() {
        return pl;
    }
 
    public double getCap() {
        return cap;
    }
}