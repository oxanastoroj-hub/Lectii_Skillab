class MathHelper {
    // O constantă statică
    public static final double PI = 3.14159;

    // O metodă statică utilitară. Primește tot ce are nevoie prin parametri.
    public static int aduna(int a, int b) {
        return a + b;
    }

    public static double calculeazaArieCerc(double raza) {
        // O metodă statică poate accesa un câmp static.
        return PI * raza * raza;
    }
}

public class L8TestCalculator {
    public static void main(String[] args) {
        // Apelăm metodele direct pe clasă.
        int suma = MathHelper.aduna(5, 10);
        System.out.println("Suma este: " + suma);

        double arie = MathHelper.calculeazaArieCerc(10);
        System.out.println("Aria cercului este: " + arie);
    }
}
