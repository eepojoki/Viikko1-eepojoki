package viikko1;

public class Henkilo
{
    public String nimi;
    public int ika;
    public String sahkoposti;
    public Henkilo(String nimi, int ika, String sahkoposti)
    {
        this.nimi = nimi;
        this.ika = ika;
        this.sahkoposti = sahkoposti;

    }
    public String esittele()
    {
        return nimi + ", " + ika + " vuotta, " + sahkoposti;
    }
}