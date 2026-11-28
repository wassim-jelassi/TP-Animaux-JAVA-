public class Chat extends Animal implements Criant, Deplacable {
    public Chat(String nom, int age) {
        super(nom, age);
    }
    @Override
    public void deplacer() {
        System.out.println(nom + " saute.");
    }
    @Override
    public void crier() {
        System.out.println(nom + " miaule.");
    }
}