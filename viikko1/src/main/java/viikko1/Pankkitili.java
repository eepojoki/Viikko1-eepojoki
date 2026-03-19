package viikko1;

public class Pankkitili
{
    public String omistaja;
    public double saldo;

    public Pankkitili(String omistaja, double saldo)
    {
        this.omistaja = omistaja;
        this.saldo = saldo;
    }
    public void talleta(double maara)
    {
        if(maara > 0)
        {
            saldo+=maara;
        }
    }
    public void nosta(double maara)
    {
        if (maara > 0 && saldo >= maara)
        {
            saldo-=maara;
        }
    }
    public String ToString()
    {
        return "'Pankkitili [omistaja=" + omistaja + ", saldo=" + saldo + "]'";
    }
}

