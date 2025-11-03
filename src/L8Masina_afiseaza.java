 // definsc clasa. aceasta clasa poate fi utilizata ulterior ca un tip de date L8Masina
class L8Masina {

    //definesc campurile = varoiabile clasei
     public String marca;
     public String model;
     public int anFabricatie;
     public double vitezaCurenta;


     // Metodă care modifică starea (vitezaCurenta)
     // Nu returnează nimic (void) și primește un parametru.
     public void accelereaza(double crestereViteza)
     {
         // this.vitezaCurenta - se refera la campl clasei
         // cresteViteza - parametrul metodei
         this.vitezaCurenta += crestereViteza;
         System.out.println("Mașina accelerează la " + this.vitezaCurenta + " km/h.");
     }

     // Metodă care returnează o valoare (String) și nu are parametri.
     public String getDescriere() {
         return "Masina: " + this.marca + " " + this.model;
     }

    // Construcror
     public L8Masina (String marcaNoua, String modelNou, int anNou)
     {
         this.marca = marcaNoua;
         this.model = modelNou;
         this.anFabricatie = anNou;
         this.vitezaCurenta = 0;
//         marca = marcaNoua;
//         model = modelNou;
//         anFabricatie = anNou;
//         vitezaCurenta = 0;

     }
     // metoda care definește cum se afișează obiectul
     @Override
     public String toString()
     {
         return "Masina: " + marca + " " + model + " (" + anFabricatie + ")";
     }
}

public class L8Masina_afiseaza {
    public static void main(String[] args)
    {
        L8Masina masina = new L8Masina("Toyota","Highlander", 2025);
        System.out.println(masina);



    }
}

