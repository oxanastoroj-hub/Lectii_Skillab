class Calculator {

    //metoda1
    public int calculeazaSuma (int xx, int yy)
    {
        System.out.println("Se apelează versiunea cu int...");
        return xx+yy;
    }

    //metoda2
    public double calculeazaSuma (double xx, double yy)
    {
        System.out.println("Se apelează versiunea cu double...");
        return xx+yy;
    }

    //metoda3
    public int calculeazaSuma (int array[])
    {
        System.out.println("Se apelează versiunea cu Array...");
        int suma = 0;
        for (int numar : array)
        {
            suma += numar;
        }
        return suma;
    }

}


public class L8TestCalculatorAvansat {
    static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.calculeazaSuma(2,4));
        System.out.println(calc.calculeazaSuma(2.2,4.4));
        int[] arrayNumere = {1,2,3,4,5};
        System.out.println(calc.calculeazaSuma(arrayNumere));
    }
}
