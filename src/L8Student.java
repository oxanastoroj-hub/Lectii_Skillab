 class Student {
     private String nume;
     private int nota;

     //constructor

     public Student(String nume, int nota) {
         this.nume = nume;
         this.nota = nota;
     }

     public void afiseazaDetalii() {
         System.out.println( this.nume + " are nota " + this.nota);
     }

     public void setNota(int nouaNota) {
         if (nouaNota >= 1 && nouaNota <= 10) {
             this.nota = nouaNota;
             System.out.println("Nota actuala " + this.nota);
         } else {
             System.out.println("Eroare. Nota tre s fie intre 1 si 10");
         }
     }
 }

    public class L8Student {
        static void main(String[] args) {
            Student s1 = new Student("Ion", 7);
            s1.afiseazaDetalii();

            s1.setNota(9);
            s1.afiseazaDetalii();

            s1.setNota(11);
            s1.afiseazaDetalii();

        }

    }

