enum ZiSaptamana {
    LUNI,
    MARTI,
    MIERCURI,
    JOI,
    VINERI,
    SAMBATA,
    DUMINICA
}

class L8ZieleSaptamanii {
    public void afiseazaZi (ZiSaptamana ziua)
    {
        String mesaj;

        switch (ziua)
        {
            case LUNI:
            case MARTI:
            case MIERCURI:
            case JOI:
            case VINERI:
                mesaj = "Zi lucratoare";
            break;
            case SAMBATA:
            case DUMINICA:
                mesaj = "Weekend";
            break;
            default:
                mesaj = "Ziua necunoscuta";
            break;
        }
        System.out.println(mesaj);
    }


   static void main(String[] args) {

        L8ZieleSaptamanii zile = new L8ZieleSaptamanii();

        zile.afiseazaZi(ZiSaptamana.LUNI);
        zile.afiseazaZi(ZiSaptamana.DUMINICA);

    }
}
