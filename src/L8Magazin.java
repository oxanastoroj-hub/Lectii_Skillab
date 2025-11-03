class Produs  {
    //campuri
    private String nume;
    private double pret;
    private String categorie;

    //constructor1
    public Produs (String nume, double pret, String categorie)
    {
        this.nume = nume;
        this.pret = pret;
        this.categorie = categorie;
    }


    //constructor2
    public Produs (String nume, double pret)
    {
        this.nume = nume;
        this.pret = pret;
        this.categorie = "General";
    }

    //constructor3
    public Produs (String nume)
    {
        this.nume = nume;
        this.pret = 111.11;
        this.categorie = "Panificatie";
    }

    public void afiseaza ()
    {
        System.out.println("Produs: " + nume + " Pret: " + pret + " Categorie: " + categorie);
    }

}


public class L8Magazin {
    static void main(String[] args) {
        Produs produs1 = new Produs("Paine", 5.55, "Bruterie");
        Produs produs2 = new Produs("Deodorant", 20.76);
        Produs produs3 = new Produs("Cheaun de lut");

        produs1.afiseaza();
        produs2.afiseaza();
        produs3.afiseaza();
    }
}
