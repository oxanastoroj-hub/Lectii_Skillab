class ContBancar {

        private double sold; // Câmpul este privat, protejat!

        // Metodă publică pentru a depune bani (controlat)
        public void depune(double suma) {
            if (suma > 0) {
                this.sold += suma;
                System.out.println("S-au depus: " + suma);
            } else {
                System.out.println("Suma trebuie sa fie pozitivă!");
            }
        }

        // Metodă publică pentru a vedea soldul (doar citire)
        public double getSold() {
            return this.sold;
        }
    }

    public class L8ContBancar {
        public static void main(String[] args) {
           ContBancar cont = new ContBancar();
            // cont.sold = 100; // EROARE DE COMPILARE! 'sold' has private access.
            cont.depune(500);
            cont.depune(-50); // Afișează eroare, soldul rămâne neschimbat.
            cont.depune(200);
            System.out.println("Sold curent: " + cont.getSold());
        }
    }
