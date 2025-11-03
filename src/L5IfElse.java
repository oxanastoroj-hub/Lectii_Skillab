public class L5IfElse {
    public static void main(String[] args) {
        int nota = 7;

        if (nota >= 5) {
            System.out.println("Felicitari! Ai promovat examenul.");
        } else {
            System.out.println("Ne pare rau, ai picat. Mai incearca!");
        }

        // Exemplu cu else-if
        int scor = 85;
        char calificativ;

        if (scor >= 90) {
            calificativ = 'A';
        } else if (scor >= 80) {
            calificativ = 'B';
        } else if (scor >= 70) {
            calificativ = 'C';
        } else {
            calificativ = 'D';
        }
        System.out.println("Calificativul tau este: " + calificativ); // Output: B

        // operator Ternar
        // Sintaxă:
        //variabila = (conditie) ? valoareDacaTrue : valoareDacaFalse;

        // Daca calificativ este [0: 80] etse bine, daca [81: 100] este foarte bine

        String CalifTernar = (scor > 80) ? "Foarte Bine" : "Bine";
        System.out.println("Calificativul tau ternar este: " + CalifTernar);



    }
}
