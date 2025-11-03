public class L8ComparaViteza {
    public String marca;
    public String model;
    public double vitezaCurenta;

    // Constructorul
    public L8ComparaViteza(String marca, String model)
    {
        this.marca = marca;  // "this.marca" → câmpul clasei
        this.model = model;  // "model" → parametrul metodei
        this.vitezaCurenta = 0;
    }

    // Metodă care folosește "this" pentru a accesa viteza mașinii curente
    public void accelereaza(double crestereViteza)
    {
        this.vitezaCurenta += crestereViteza;
        System.out.println(this.marca + " " + this.model + " accelerează la " + this.vitezaCurenta + " km/h");
    }

    // Metodă care compară 2 mașini
    public void comparaCu(L8ComparaViteza altaMasina)
    {
        if (this.vitezaCurenta > altaMasina.vitezaCurenta)
        {
            System.out.println(this.marca + " e mai rapidă decât " + altaMasina.marca);
        }
        else if (this.vitezaCurenta < altaMasina.vitezaCurenta)
        {
            System.out.println(this.marca + " e mai lenta decât " + altaMasina.marca);
        }
        else
        {
            System.out.println("Ambele mașini au aceeași viteză!");
        }
    }

    public static void main(String[] args)
    {
        // Creăm 2 obiecte diferite (2 mașini)
        L8ComparaViteza m1 = new L8ComparaViteza("Toyota", "Highlander");
        L8ComparaViteza m2 = new L8ComparaViteza("BMW", "X5");

        // Fiecare mașină accelerează separat
        m1.accelereaza(60);   // aici "this" = m1
        m2.accelereaza(80);   // aici "this" = m2

        // Comparam mașinile
        m1.comparaCu(m2);     // "this" = m1, "altaMasina" = m2
        m2.comparaCu(m1);

    }



}