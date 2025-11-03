import java.util.Arrays;

public class L7TestJaggedAray {
    public static void main(String[] args) {

        // Array cu diferit numar de elemente in randuri

        int[][] jaggedArray = new int[3][];
        jaggedArray[0] = new int[]{1, 2};       // Primul rând are 2 coloane
        jaggedArray[1] = new int[]{3, 4, 5};   // Al doilea rând are 3 coloane
        jaggedArray[2] = new int[]{6};         // Al treilea rând are 1 coloană

        System.out.println("Jagged Array");
        for (int i = 0; i < jaggedArray.length; i++)
        {
            System.out.print("row " + i + ": ");
            for (int j = 0; j < jaggedArray[i].length; j++)
            {
                System.out.print(jaggedArray[i][j] + ", ");
            }
            System.out.println();
        }



        // Alt exemplu FOR EACH din lista
        String[][] mediiDeTest = {
                {"Windows", "Chrome"},
                {"Windows", "Firefox"},
                {"macOS", "Safari"},
                {"Linux", "Chrome"}
                // ... și așa mai departe
        };

        System.out.println("Pornesc suita de teste pe următoarele configurații:");
        for (String[] config : mediiDeTest) {
            String os = config[0];
            String browser = config[1];
            System.out.println("Rulare pe: " + os + " cu browser-ul " + browser);
            // Aici ar urma codul care pornește testul cu configurația respectivă
        }


    }
}
