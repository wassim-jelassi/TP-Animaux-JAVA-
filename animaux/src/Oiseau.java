public class Oiseau extends Animal implements Criant, Deplacable {
    public Oiseau(String nom, int age) {
        super(nom, age);
    }
    @Override
    public void deplacer() {
        System.out.println(nom + " vole.");
    }
    @Override
    public void crier() {
        System.out.println(nom + " chante.");
    }
}