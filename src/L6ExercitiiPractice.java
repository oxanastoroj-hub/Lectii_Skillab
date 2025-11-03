import java.util.Scanner;

public class L6ExercitiiPractice {
    public static void main(String[] args) {
// ========== EXERCITIU 1 ===============
        System.out.println("Excitiul 1");
        //Scrie un program care folosește o buclă while pentru a afișa numărătoarea inversă de la 10 la 1,
        // urmată de mesajul "Lansare!".

        System.out.println(" Folisind Bucla, afișa numărătoarea inversă de la 10 la 1, urmată de mesajul \"Lansare!\"");

        int i = 10;

        while ( i > 0)
        {
            System.out.println(i);
            i--;
        }

        System.out.println("Lansare!");



// ========== EXERCITIU 2 ===============

        System.out.println();
        System.out.println("Excitiul 2");
        System.out.println("Validarea parolei");

        //Scrie un program care cere utilizatorului să introducă o parolă.
        // Folosind o buclă do-while, programul va continua să ceară parola până când aceasta are o lungime de cel puțin 8 caractere.

        Scanner scannerPsw = new Scanner(System.in);
        String parola;

        do
        {
            System.out.print("Introdu o parola (minim 8 caractere): ");
            parola = scannerPsw.nextLine();
        }
        while
        (
            parola.length() < 8
        );

        System.out.println("Parola acceptata!");
        scannerPsw.close();

// ========== EXERCITIU 3 ===============

        System.out.println();
        System.out.println("Excitiul 3");
        System.out.println("Cauta in ARRAY");

        //Scrie un program care iterează printr-un array de string-uri. Dacă găsește cuvântul "STOP",
        // se oprește și afișează "Comanda de oprire gasita!".
        // Programul trebuie să ignore (să sară peste) orice string care este gol

        String [] text = {"", "ffs", "3424", "vdf", "ewrwer", "ert", "STOP", "432", "STOP", ""};

        for (String comanda : text)
        {
            if (comanda.isEmpty())
            {
                continue;
            }

            if (comanda.equals("STOP"))
            {
                System.out.println("Comanda de oprire gasita!");
                break;
            }

        System.out.println("Procesez comana: " + comanda);

        }

// ========== EXERCITIU 4 ===============

        System.out.println();
        System.out.println("Excitiul 4");
        System.out.println("Căutare optimizată");

        //Creează o metodă care primește un array de email-uri și un email de căutat.
        // Metoda trebuie să returneze true de îndată ce găsește email-ul în array
        // și false dacă parcurge tot array-ul și nu îl găsește.
        // Folosește return pentru a face metoda cât mai eficientă



    }
}

