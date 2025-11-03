// Declarăm un tip nou, numit StatusTest
enum StatusTest {
    PASSED,
    FAILED,
    SKIPPED,
    BLOCKED
}


class RezultatTest {

    private String testId;
    private StatusTest status;

    public RezultatTest (String testIdNew, StatusTest statusNew)
    {
        this.testId = testIdNew;
        this.status = statusNew;
    }

    //necesar pentru variabile private
    public StatusTest getStatus() {
        return this.status;
    }

    // metoda care definește cum se afișează obiectul
    @Override
    public String toString()
    {
        return "TC ID: " + testId + " has status - " + status;
    }
}

public class L8EnumTestRunner {
    static void main(String[] args) {
        RezultatTest r1 = new RezultatTest("TC1", StatusTest.FAILED);
        RezultatTest r2 = new RezultatTest("TC2", StatusTest.PASSED);

        System.out.println(r1);
        System.out.println(r2);

        RezultatTest r3 = new RezultatTest("TC3", StatusTest.SKIPPED);
        StatusTest s = r3.getStatus();
        System.out.println(s);

    }
}
