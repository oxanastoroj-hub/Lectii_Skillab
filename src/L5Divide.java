public class L5Divide {
    static void main(String[] args) {
        int nr1 = 10;
        int nr2 = 3;
        int impartire1 = nr1 / nr2;
        int impartire2 = nr1 % nr2;

        double nr3 = 10;
        double nr4 = 3;
        double impartire3 = nr3 / nr4;
        double impartire4 = nr3 % nr4;



        System.out.println("impartire1 " + impartire1); // de cate ori 3 este cuprins in 10 cand nr1 si nr2 sunt INT
        System.out.println("impartire2 " + impartire2); // restul impartirii cand nr1 si nr2 sunt INT

        System.out.println("impartire3 " + impartire3); // impartitea 10 la 3 cand nr3 si nr4 sunt DOUBLE
        System.out.println("impartire4 " + impartire4); // restul impartirii cand nr3 si nr4 sunt DOUBLE

    }
}
