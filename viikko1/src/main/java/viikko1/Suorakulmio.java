package viikko1;

public class Suorakulmio
{
    public double leveys;
    public double korkeus;

    public Suorakulmio(double Leveys, double Korkeus)
    {
        this.korkeus = Korkeus;
        this.leveys = Leveys;
    }
    public double pintaAla()
    {
        return leveys * korkeus;
    }
    public double piiri()
    {
        return 2 * (leveys + korkeus);
    }
}
