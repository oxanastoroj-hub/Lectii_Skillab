public class L5PrimitiveTypes {
    public static void main(String[] args) {
        //numere intregi
        int populatieEuroAsia = 2100000000; // -2.1 miliarde la 2.1 miliarde
        long populatiaLumii = 8000000000L; // 'L' este obligatoriu. Foarte mare (se termină cu L)
        byte numarScurt = 3; // de la -128 pana la 127
        short numarShort = -32768; // de la -32,768 pana la 32,767

        // Numere reale
        double pretProdus = 199.99; // Numere cu zecimale, precizie dublă
        float acceleratieG = 9.8f; // 'f' la final este obligatoriu. Numere cu zecimale, precizie simplă (se termină cu f)

        // Alte tipuri
        char initialaNume = 'A'; // Un singur caracter Unicode (între apostrofuri: 'A')
        boolean esteInscris = true;  // true sau false

        System.out.println("INT: " + populatieEuroAsia);
        System.out.println("LONG: " + populatiaLumii);
        System.out.println("BYTE: " + numarScurt);
        System.out.println("SHORT: " + numarShort);
        System.out.println("DOUBLE: " + pretProdus);
        System.out.println("FLOAT: " + acceleratieG);
        System.out.println("CHAR: " + initialaNume);
        System.out.println("BOOLEAN: " + esteInscris);

    }
}
