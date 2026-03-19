package viikko1;

public class AutoKuvausMain
{public static void main(String[] args) {
    Auto auto1 = new Auto("Toyota", "Corolla", 2020);
    Auto auto2 = new Auto("Ford", "Focus", 2018);
    Auto auto3 = new Auto("Tesla", "Model 3", 2023);
    System.out.println(auto1.kuvaus());
    System.out.println(auto2.kuvaus());
    System.out.println(auto3.kuvaus());
}
}