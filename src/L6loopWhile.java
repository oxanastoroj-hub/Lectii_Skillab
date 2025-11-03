import java.util.Scanner;

public class L6loopWhile {
    public static void main(String[] args) {
        int numarSecret = 7;
        int numarGhicit = 0;
        Scanner scanner = new Scanner(System.in); //tip scanner - permite sa cer utilzatorului sa introduca ceva cu tastatura

        System.out.println("Ghiceste numarul secret intre 1 si 10!");

        while (numarGhicit != numarSecret) {
            System.out.print("Introdu numarul tau: ");

// verificam daca utilizatorul a introdus un INT
            if (scanner.hasNextInt())
            {
                numarGhicit = scanner.nextInt();

                if (numarGhicit == numarSecret)
                {
                    System.out.println("Felicitari! Ai ghicit numarul secret: " + numarSecret);
                }
                else if (numarGhicit < 1 || numarGhicit > 10)
                {
                    System.out.println("Numarul trebuie sa fie intre 1 si 10!");
                }
                else
                {
                    System.out.println("Mai incearca!");
                }
            }
            else
            {
                // valoare invalida – nu este int
                System.out.println("Valoarea introdusa nu este un numar intreg!");
                scanner.next(); // consumam valoarea gresita ca sa putem citi alta
            }
        }

        scanner.close();

    }
}

//import java.util.Scanner;
//
//public class GhicesteNumarul {
//    public static void main(String[] args) {
//        int numarSecret = 7;
//        int numarGhicit = 0;
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Ghiceste numarul secret intre 1 si 10!");
//
//        while (numarGhicit != numarSecret) {
//            System.out.print("Introdu numarul tau: ");
//            numarGhicit = scanner.nextInt();
//        }
//
//        System.out.println("Felicitari! Ai ghicit numarul secret: " + numarSecret);
//        scanner.close();
//    }
//}


