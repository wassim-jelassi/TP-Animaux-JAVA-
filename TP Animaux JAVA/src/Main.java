public class Main {
    public static void main(String[] args) {
        Animal[] animaux = {
                new Chien("Rex", 5),
                new Chat("Mimi", 3),
                new Oiseau("Tweety", 1)
        };

        for (Animal a : animaux) {
            a.manger();
            a.deplacer();
            ((Criant) a).crier();
        }
    }
}