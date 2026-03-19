package viikko1;

public class SuoraKulmioMain
{
    public static void main(String[] args)
    {
        Suorakulmio S1 =new Suorakulmio(5.0,3.0);
        Suorakulmio S2 =new Suorakulmio( 10.0, 7.5);

        System.out.println("leveys = "+ S1.leveys + " " +"korkeus = "+S1.korkeus + " → " + "pinta-ala" + " " + S1.pintaAla()+ " " +"piiri" + " " + S1.piiri());
        System.out.println("leveys= "+ S2.leveys + " " +"korkeus = "+S2.korkeus + " → " + "pinta-ala" + " " + S2.pintaAla()+ " " +"piiri" + " " + S2.piiri());
    }

}
