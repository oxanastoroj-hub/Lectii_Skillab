public class L6ExecritiulCautaMailInArray {

    public static boolean findEmail(String[] emails, String emailToFind) {
        for (String email : emails) {
            if (email.equalsIgnoreCase(emailToFind)) {
                return true; // Am gasit, iesim imediat din metoda
            }
        }
        return false; // Am terminat bucla, deci nu l-am gasit
    }

    public static void main(String[] args) {

        // ========== EXERCITIU 4 ===============

        System.out.println();
        System.out.println("Excitiul 4");
        System.out.println("Căutare optimizată");

        //Creează o metodă care primește un array de email-uri și un email de căutat.
        // Metoda trebuie să returneze true de îndată ce găsește email-ul în array
        // și false dacă parcurge tot array-ul și nu îl găsește.
        // Folosește return pentru a face metoda cât mai eficientă

        String[] emailList = {"ana@test.com", "bogdan@test.com", "vlad@test.com"};
        System.out.println(findEmail(emailList, "bogdan@test.com")); // true
        System.out.println(findEmail(emailList, "mihai@test.com"));  // false
    }





}
