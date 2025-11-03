public class L6SumaNumere {
    public static void main(String[] args) {
        // suma numerelor de la 1 la x
        System.out.println();
        System.out.println("suma numerelor de la 1 la x");

      int suma = 0;
      int numar = 100;

      for (int i = 1; i <= numar; i++) {
          suma += i;
      }
        String mesaj = String.format("Suma a %d numere este %d", numar, suma);
        System.out.println(mesaj);

        // . Folosind o buclă for-each, scrie un program care numără câte teste au statusul "PASSED"

        // Sintaxa
//        for (TipulElementului numeVariabila : colectia) {
//            // Folosește numeVariabila pentru a accesa elementul curent
//        }

        System.out.println();
        System.out.println("Folosind o buclă for-each, scrie un program care numără câte teste au statusul \"PASSED\" ");

        String[] status = {"PASSED", "FAILED", "PASSED", "SKIPPED", "PASSED"};
        int numarPassed = 0;

        for (String statusCalc : status) {
            if (statusCalc.equals("PASSED")) {
                numarPassed++;
            }
        }
        System.out.println(status);
        System.out.println("Numarul de teste trecute: " + numarPassed);

    }

}
