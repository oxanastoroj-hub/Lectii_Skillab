public class L5EercitiiPractice {
    public static void main(String[] args) {
        // ========== EXERCITIU 1 ===============

        //Scrie un program care declară și inițializează variabile pentru a stoca următoarele informații:
        // vârsta ta (int),
        // dacă ești angajat (boolean),
        // prima literă a prenumelui tău (char)
        // și salariul dorit (double).
        // Apoi afișează aceste valori în consolă.

        int varsta = 41;
        boolean esteAngajat = true;
        char PrimaLiteraNumelui = 'O';
        double salariuDorit = 20000.99;

        System.out.println("varsta mea este: " + varsta);
        System.out.println("Sunt angajata? " + esteAngajat);
        System.out.println("PrimaLiteraNumelui: \'" + PrimaLiteraNumelui + "\'");
        System.out.println("Salariu dorit: " + salariuDorit + " RON");

        // ========== EXERCITIU 2 ===============
        System.out.println();
        System.out.println("Exercitiu 2");
        //Ai un string String email = "nume.prenume@test.com";.
        // Scrie cod care să verifice dacă email-ul conține caracterul "@"
        // și să afișeze numele de utilizator (partea dinaintea "@") cu litere mari.

        String mail = "oxana.storoj@gmail.com";
                boolean contineArond = mail.contains("@");
        int indexOfArond = mail.indexOf("@");

        System.out.println("Mailul este: " + mail);
        // Verifică dacă conține "@"
        System.out.println("Contine @?: " + contineArond);

        // Extrage username-ul
        System.out.println("Index of @: " + indexOfArond);
        String numeUtilizator = mail.substring(0, indexOfArond);

        // Afișează cu majuscule
        System.out.println("Nume Utilizator: " + numeUtilizator.toUpperCase());

        // ========== EXERCITIU 3 an bisect ===============
        System.out.println();
        System.out.println("Exercitiu 3");
        System.out.println("An bisect");

        //Scrie un program care verifică dacă un an (stocat într-o variabilă int) este bisect.
        // Un an este bisect dacă este divizibil cu 4, cu excepția anilor divizibili cu 100, dar nu și cu 400.
        // (Ex: 2000 și 2024 sunt bisecți; 1900 și 2023 nu sunt).

        //int anNonBisect1900 = 1900;
        //int anNonBisect2025 = 2025;
        //int anBisect = 1984;

            int an = 1900;
            boolean esteBisect = (an % 4 == 0 && an % 100 != 0) || (an % 400 == 0);

            if (esteBisect) {
                System.out.println(an + " este un an bisect.");
            } else {
                System.out.println(an + " nu este un an bisect.");
            }

        // ========== EXERCITIU 4 SWITH ===============
        System.out.println();
        System.out.println("Exercitiu 4");
        System.out.println("Swith");


//    switch (variabila) {
//        case valoare1: cod de executat
//            break; // Oprește execuția și iese din switch
//        case valoare2: cod de executat
//            break;
//        default: cod executat dacă nicio valoare nu se potrivește
//    }

        // Cerință: Scrie un program care simulează un calculator.
        // Ai 3 variabile: double a = 10;, double b = 5; și char operator = '*';.
        // Folosește o structură switch pentru a calcula rezultatul corect în funcție de operator (+, -, *, /)
        // și afișează-l. Include și un caz default pentru operatori invalizi.

        double a = 10;
        double b = 5;
        char operator = '*';
        double rezultat = 0;

        switch (operator) {
            case '+': rezultat = a + b; break;
            case '-': rezultat = a - b; break;
            case '*': rezultat = a * b; break;
            case '/': rezultat = a / b; break;
            default: System.out.println("Operator invalid!"); return;
        }
        System.out.println("Rezultatul este: " + rezultat);

    }
}
