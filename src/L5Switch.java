public class L5Switch {
    public static void main(String[] args) {

//    switch (variabila) {
//        case valoare1:
//            // cod de executat
//            break; // Oprește execuția și iese din switch
//        case valoare2:
//            // cod de executat
//            break;
//        default:
//            // cod executat dacă nicio valoare nu se potrivește
//    }

        int ziua = 3;
        String numeZi;

        switch (ziua) {
            case 1: numeZi = "Luni"; break;
            case 2: numeZi = "Marti"; break;
            case 3: numeZi = "Miercuri"; break;
            case 4: numeZi = "Joi"; break;
            case 5: numeZi = "Vineri"; break;
            default: numeZi = "Weekend"; break;
        }
        System.out.println("Astazi este: " + numeZi); // Output: Miercuri


    }
}
