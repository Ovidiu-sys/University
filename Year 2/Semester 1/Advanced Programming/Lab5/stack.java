// 1.Implementaţi o clasa ce descrie parţial o stivă de numere întregi cu operaţiile de adăugare a unui element, respective de scoatere a
//elementului din vârful stivei. Dacă presupunem că stiva poate memora maxim 100 de elemente, ambele operaţii pot provoca excepţii.
// Pentru a personaliza aceste excepţii se va crea o clasă specifică denumită ExceptieStiva.


class ExceptieStiva extends Exception {
    public ExceptieStiva() {
        super("Eroare la efectuarea operației asupra stivei!");
    }

    public ExceptieStiva(String mesaj) {
        super(mesaj);
    }
}

class Stiva {
    private static final int capacitate = 100;
    private int[] elemente;
    private int varf;

    public Stiva() {
        this.elemente = new int[capacitate];
        this.varf = -1;
    }

    public void adauga(int valoare) throws ExceptieStiva {
        if (varf >= capacitate - 1) {
            throw new ExceptieStiva("Stiva este plină! Nu se mai poate adăuga elementul: " + valoare);
        }
        elemente[++varf] = valoare;
    }

    public int scoate() throws ExceptieStiva {
        if (varf < 0) {
            throw new ExceptieStiva("Stiva este goală! Nu există elemente de extras.");
        }
        return elemente[varf--];
    }

    public int getNumarElemente() {
        return varf + 1;
    }
}

public class Main {
    public static void main(String[] args) {
        Stiva stiva = new Stiva();

        try {
            stiva.adauga(10);
            stiva.adauga(20);
            stiva.adauga(30);

            System.out.println("Element scos din vârf: " + stiva.scoate());
            System.out.println("Element scos din vârf: " + stiva.scoate());
            System.out.println("Element scos din vârf: " + stiva.scoate());

            System.out.println("Încercare scoatere din stiva goală");
            stiva.scoate();
        } catch (ExceptieStiva e) {
            System.out.println("Excepție prinsă: " + e.getMessage());
        }

        try {
            System.out.println("\nUmplerea stivei până la capacitatea maximă (100)");
            for (int i = 1; i <= 101; i++) {
                stiva.adauga(i);
            }
        } catch (ExceptieStiva e) {
            System.out.println("Excepție prinsă la elementul 101: " + e.getMessage());
        }
    }
}

