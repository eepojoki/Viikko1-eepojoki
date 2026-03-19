package viikko1;

public class AutoMain {
    public static void main(String[] args)
    {
        Auto auto1 = new Auto("Toyota", "Corolla", 2020);
        Auto auto2 = new Auto( "Ford","Focus", 2018);
        Auto auto3 = new Auto("Tesla", "Model 3", 2023);

        System.out.println(auto1.merkki + " " + auto1.malli + " (" +auto1.vuosimalli + ")");
        System.out.println(auto2.merkki + " " + auto2.malli + " (" +auto2.vuosimalli + ")");
        System.out.println(auto3.merkki + " " + auto3.malli + " (" +auto3.vuosimalli + ")");
    }
}
