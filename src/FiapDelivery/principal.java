package FiapDelivery;
public class principal {
    public static void main(String[] args) {
 
        caminhao c1 = new caminhao("AVC9084", 5000, 6);
        moto m1 = new moto("MPX3761", 100, true);
 
        pacote p1 = new pacote("PCT8236", 10.5, "Pendente");
 
        rota r1 = new rota(p1, c1);
        r1.vai();
 
        rota r2 = new rota(p1, m1);
        r2.vai();
    }
}