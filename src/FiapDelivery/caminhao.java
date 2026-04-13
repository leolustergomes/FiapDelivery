package FiapDelivery;
public class caminhao extends veiculo {
    private int eixos;
 
    public caminhao(String pl, double cap, int eixos) {
        super(pl, cap);
        this.eixos = eixos;
    }
 
    public int getEixos() {
        return eixos;
    }
}