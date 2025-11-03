enum Prioritate
{
    LOW(1), MEDIUM(2), HIGH(5), CRITICAL(10);

    private final int cod; //camp privat si final

    //constructor unui enum este intodeauna priavat
    Prioritate(int cod)
    {
        this.cod = cod;
    }

    public int getCod()
    {
        return this.cod;
    }
}



public class L8NivelulDePrio {
    static void main(String[] args) {
        System.out.println("(\"Niveluri de prioritate și codurile lor:\"");

        for (Prioritate p : Prioritate.values())
        {
            System.out.println(" - Prioritatea " + p.name() + " are cod - " + p.getCod());
        }
    }
}
