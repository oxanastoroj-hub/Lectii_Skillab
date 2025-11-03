 class Masina {
     // Câmp de instanță: fiecare mașină are propria marcă.
     private String marca;

     // Câmp static: un singur contor pentru TOATE mașinile.
     private static int numarMasiniCreate = 0;

     public Masina(String marca) {
         this.marca = marca;
         numarMasiniCreate++; // Incrementăm contorul static de fiecare dată când creăm o mașină nouă.
         System.out.println("S-a creat mașina cu marca " + this.marca);
     }

     // Metodă statică pentru a accesa un câmp static
     public static int getNumarMasiniCreate() {
         return numarMasiniCreate;
     }
 }

 public class L8Fabrica {
     public static void main(String[] args) {
         System.out.println("Numărul inițial de mașini: " + Masina.getNumarMasiniCreate());

         Masina masina1 = new Masina("Dacia");
         Masina masina2 = new Masina("Ford");

         // Putem apela metoda statică direct pe clasă, nu avem nevoie de un obiect.
         System.out.println("Numărul total de mașini create: " + Masina.getNumarMasiniCreate()); // Va afișa 2
     }
 }
