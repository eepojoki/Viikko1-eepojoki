package viikko1;

public class HenkiloMain
{ public static void main(String[] args)
{
    Henkilo henkilo1 = new Henkilo("Matti Meikalainen", 25, "matti@example.com");
    Henkilo henkilo2 = new Henkilo("Liisa Virtanen", 30, "liisa@example.com");

    System.out.println(henkilo1.esittele());
    System.out.println(henkilo2.esittele());

}
}