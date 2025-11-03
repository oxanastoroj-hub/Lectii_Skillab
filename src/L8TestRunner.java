// Fisier: Prioritate.java
enum PrioritateTC {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}
// Fisier: Status.java
enum Status {
    PENDING,
    EXECUTING,
    PASSED,
    FAILED
}

class TestCase {
    // Câmpuri de instanță
    private final String id; // ID-ul nu poate fi schimbat odată setat
    private String nume;
    private PrioritateTC prioritate;
    private Status status;

    // Câmp static pentru a număra toate testele create
    private static int totalTesteCreate = 0;

    // ----- CONSTRUCTORI SUPRAÎNCĂRCAȚI -----

    // Constructor 1: Cel mai detaliat
    public TestCase(String id, String nume, PrioritateTC prioritate) {
        this.id = id;
        this.nume = nume;
        this.prioritate = prioritate;
        this.status = Status.PENDING; // Statusul inițial este mereu PENDING
        totalTesteCreate++; // Incrementăm contorul la fiecare creare
    }

    // Constructor 2: Doar cu ID și nume, prioritatea este default MEDIUM
    public TestCase(String id, String nume) {
        this(id, nume, PrioritateTC.MEDIUM); // Apelăm primul constructor (chaining)
    }

    // ----- METODE -----

    public void executaTest(boolean aTrecut) {
        this.status = Status.EXECUTING;
        System.out.println("Se execută testul [" + this.id + "]: " + this.nume);

        // Simulăm execuția
        if (aTrecut) {
            this.status = Status.PASSED;
        } else {
            this.status = Status.FAILED;
        }
        System.out.println("Testul a fost finalizat cu statusul: " + this.status);
    }

    public void afiseazaDetalii() {
        System.out.println(
                "Detalii Test Case:" +
                        "\n  - ID: " + this.id +
                        "\n  - Nume: " + this.nume +
                        "\n  - Prioritate: " + this.prioritate +
                        "\n  - Status: " + this.status
        );
    }

    // Metodă statică pentru a accesa contorul
    public static int getTotalTesteCreate() {
        return totalTesteCreate;
    }
}



public class L8TestRunner {
    public static void main(String[] args) {
        System.out.println("Inițial, avem " + TestCase.getTotalTesteCreate() + " teste create.\n");

        // Creăm teste folosind diverși constructori
        TestCase testLogin = new TestCase("TC-01", "Verificare login cu user valid");
        TestCase testCheckout = new TestCase("TC-02", "Finalizare comandă", PrioritateTC.CRITICAL);
        TestCase testInterfata = new TestCase("TC-03", "Verificare elemente UI pe homepage", PrioritateTC.LOW);

        // Afișăm starea inițială
        testLogin.afiseazaDetalii();
        System.out.println("---");

        // Executăm testele
        testLogin.executaTest(true); // Simulăm un test care trece
        System.out.println("---");
        testCheckout.executaTest(false); // Simulăm un test care pică
        System.out.println("---");

        // Afișăm starea finală
        System.out.println("\nStarea finală a testelor:");
        testLogin.afiseazaDetalii();
        testCheckout.afiseazaDetalii();
        testInterfata.afiseazaDetalii(); // Acest test a rămas PENDING

        // Afișăm totalul folosind metoda statică
        System.out.println("\nÎn total au fost create " + TestCase.getTotalTesteCreate() + " cazuri de test.");
    }

}
