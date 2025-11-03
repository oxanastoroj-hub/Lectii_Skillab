public class L5EmailProcessor {
        public static void main(String[] args) {
            String email = "nume.prenume@test.com";
            char caracter  = 'a';

            // Verifică dacă conține "@"
            System.out.println("Este un email valid? " + email.contains("@"));

            // Găsește indexul lui "@"
            int atIndex = email.indexOf("@");
            int atIndexCorrection = atIndex + 1;

            // Extrage username-ul
            String username = email.substring(0, atIndex);

            // Afișează cu majuscule
            System.out.println("Username: " + username.toUpperCase()); // Output: NUME.PRENUME
            System.out.println("Index: " + atIndexCorrection);
        }
    }
