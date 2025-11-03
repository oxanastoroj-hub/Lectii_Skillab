//1️⃣ Ce înseamnă static:
//O metodă static aparține clasei, nu obiectului.
//Poți să o apelezi fără să creezi un obiect al clasei.
//O metodă non-static aparține obiectului și are nevoie de un obiect pentru a fi apelată.

//Exemplu simplu: calcularea pătratului unui număr
//==================Varianta STATICA:==========================

//public class L8SumaNumere {
//    // Metodă statică
//    public static int patrat(int x) {
//        return x * x;
//    }
//
//    public static void main(String[] args) {
//        int rezultat = L8SumaNumere.patrat(5); // apel direct pe clasă
//        System.out.println("Pătratul lui 5 este: " + rezultat);
//    }
//}

//Observații:
//Nu am creat niciun obiect Matematica.
//Apelul metodei este Matematica.patrat(5).

//==================Varianta NON-STATICA:==========================

// class Matematica {
//    // Metodă non-statică
//    public int patrat(int x) {
//        return x * x;
//    }
//
//    public static void main(String[] args) {
//        Matematica m = new Matematica(); // trebuie să creez obiect
//        int rezultat = m.patrat(5);      // apel pe obiect
//        System.out.println("Pătratul lui 5 este: " + rezultat);
//    }
//}

//Observații:
//Trebuie să creezi un obiect Matematica pentru a apela metoda.
//Rezultatul este exact același: 25.

//3️⃣ Concluzie:
//Caracteristică           static                   non-static
//Aparține	               clasei	                 obiectului
//Necesită obiect	        NU	                          DA
//Apel	                Clasa.metoda()	            obiect.metoda()
//Exemplu uzual	        funcții utilitare (Math.sqrt, etc.)	    comportament legat de obiect