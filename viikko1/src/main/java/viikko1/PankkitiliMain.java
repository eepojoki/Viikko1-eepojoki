package viikko1;

public class PankkitiliMain
{
    public static void main(String[] args)
    {
        Pankkitili tili1 = new Pankkitili("Matti", 1000.0);
        Pankkitili tili2 = new Pankkitili("Liisa", 2500.0);
        Pankkitili tili3 = new Pankkitili("Pekka", 500);

        tili1.talleta(500.0);
        tili2.nosta(200.0);

        System.out.println(tili1.ToString());
        System.out.println(tili2.ToString());
        System.out.println(tili3.ToString());
    }
}
