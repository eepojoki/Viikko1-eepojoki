package viikko1;

public class Auto {

    public String merkki;
    public String malli;
    public int vuosimalli;
    public Auto(String merkki, String malli, int vuosimalli)

    {
        this.merkki = merkki;
        this.malli = malli;
        this.vuosimalli = vuosimalli;
    }
    public String kuvaus()
    {
        return (merkki + " " + malli + ", vuosimalli: " + vuosimalli);
    }


}