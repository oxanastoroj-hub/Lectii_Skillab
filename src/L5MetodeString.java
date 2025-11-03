public class L5MetodeString {
    public static void main(String[] args) {
        String propozitie = "Acesta este un text de test.";
        System.out.println("Propozitia analizata este: \"" + "Acesta este un text de test." + "\"");

        // 1. Aflarea lungimii  lenght(). Include spatii
        System.out.println("Lungimea este: " + propozitie.length()); // Output: 28

        // 2. Conversia la majuscule/minuscule  toUpperCase() / toLowerCase()
        System.out.println(propozitie.toUpperCase()); // "ACESTA ESTE UN TEXT DE TEST."
        System.out.println(propozitie.toLowerCase()); // "acesta este un text de test."

        // 3. Verificarea dacă conține un sub-text (foarte util în teste!)   contains("test")
        boolean contineTest = propozitie.contains("test");
        System.out.println("Contine cuvantul 'test'? = " + contineTest); // true

        // 4. Extragerea unui sub-text (substring)
        // Extrage textul de la indexul 15 până la final
        String cuvant = propozitie.substring(15);
        System.out.println(cuvant); // "text de test."

        // 5. Afisarea variabilei in text predefinit

        String numeProdus = "Laptop Pro";
        int cantitate = 2;
        double pret = 4599.99;

        // %s - pentru String, %d - pentru numere întregi (decimal), %.2f - pentru double cu 2 zecimale
        String raport = String.format("Ati comandat %d bucati de %s la pretul de %.2f RON.", cantitate, numeProdus, pret);

        System.out.println(raport);
        // Output: Ati comandat 2 bucati de Laptop Pro la pretul de 4599.99 RON.


        // Textuk este egat cu 'TEST'
        String valoare = "TEST";

        if (valoare.equals("TEST")) {
            System.out.println("Egal cu TEST");
        } else {
            System.out.println("Nu e egal cu TEST");
        }





    }


}



