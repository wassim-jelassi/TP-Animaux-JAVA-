public class Chien extends Animal implements Criant {

    public Chien(String nom, int age) {
        super(nom, age);
    }
    @Override
    public void deplacer() {
        System.out.println(nom + " court.");
    }
    @Override
    public void crier() {
        System.out.println(nom + " aboie.");
    }
}