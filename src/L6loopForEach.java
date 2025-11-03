public class L6loopForEach {
    static void main(String[] args) {
        String[] browsere = {"Firefox", "Chrome", "Edge"};

        System.out.println("testle se vor rula pe: ");

        for (String browser : browsere){ // ruleaza pentru fiecare element element din lista browsere. Pentru colectiile de date: string, list, marticea, etc - adica ceva ce contine elemente
            System.out.println("- " + browser);
        }
    }
}
