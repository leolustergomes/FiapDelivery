package FiapDelivery;
 
public class rota {
    private pacote p1;
    private veiculo v1;
 
    public rota(pacote p1, veiculo v1) {
        this.p1 = p1;
        this.v1 = v1;
    }
 
    public void vai() {
        System.out.println("!ENTREGA!");
        System.out.println("Pacote: " + p1.getCod());
        System.out.println("Peso: " + p1.getP() + " kg");
        System.out.println("Status: " + p1.getS());
        System.out.println("Veiculo: " + v1.getPl());
    }
}