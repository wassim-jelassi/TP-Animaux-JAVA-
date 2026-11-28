
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner le nom du chien : ");
        String nom = sc.nextLine();
        System.out.print("Donner l'age du chien : ");
        int age = sc.nextInt();
        Chien a = new Chien(nom, age);
        a.manger();
        Deplacable d = (Deplacable) a;
        a.deplacer("test");
        Criant c = (Criant) a;
        c.crier();
        sc.close();
    }
}
