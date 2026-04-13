package FiapDelivery;
public class moto extends veiculo {
    private boolean bau;
 
    public moto(String pl, double cap, boolean bau) {
        super(pl, cap);
        this.bau = bau;
    }
 
    public boolean getBau() {
        return bau;
    }
}