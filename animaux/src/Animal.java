public abstract class Animal {
    String nom;
    int age;
    public Animal(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    void manger() {
        System.out.println(nom + " mange.");
    }
}