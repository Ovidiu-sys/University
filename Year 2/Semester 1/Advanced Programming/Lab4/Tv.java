// 2. Integraţi clasele Televizor şi TelevizorColor într-un program Java
//funcţional, în care să se definească câte două instanţe pentru fiecare
//din clasele de mai sus şi să se folosească metodele definite pentru a
//afişa proprietăţile instanţelor.



class Televizor {
    private String producator;
    private double diagonala;
    private double pret;

    public Televizor() {
        this.producator = "Necunoscut";
        this.diagonala = 55.0;
        this.pret = 450.0;
    }

    public Televizor(String producator, double diagonala, double pret) {
        this.producator = producator;
        this.diagonala = diagonala;
        this.pret = pret;
    }

    public String getProducator() {
        return producator;
    }

    public void setProducator(String producator) {
        this.producator = producator;
    }

    public double getDiagonala() {
        return diagonala;
    }

    public void setDiagonala(double diagonala) {
        this.diagonala = diagonala;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public void afiseazaProprietati() {
        System.out.println("Televizor -> Producător: " + producator + ", Diagonală: " + diagonala + " cm" + ", Preț: " + pret + " RON");
    }
}


class TelevizorColor extends Televizor {
    private String tipEcran;  // ex: LED, OLED, QLED
    private String rezolutie; // ex: Full HD, 4K UHD


    public TelevizorColor() {
        super(); // Apelează constructorul fără parametri din Televizor
        this.tipEcran = "LED";
        this.rezolutie = "Full HD";
    }

    public TelevizorColor(String producator, double diagonala, double pret, String tipEcran, String rezolutie) {
        super(producator, diagonala, pret);
        this.tipEcran = tipEcran;
        this.rezolutie = rezolutie;
    }

    public String getTipEcran() {
        return tipEcran;
    }

    public void setTipEcran(String tipEcran) {
        this.tipEcran = tipEcran;
    }

    public String getRezolutie() {
        return rezolutie;
    }

    public void setRezolutie(String rezolutie) {
        this.rezolutie = rezolutie;
    }

    @Override
    public void afiseazaProprietati() {
        super.afiseazaProprietati();
        System.out.println("Specificații suplimentare -> Tip ecran: " + tipEcran + ", Rezoluție: " + rezolutie);
    }
}

public class Main {
    public static void main(String[] args) {

        Televizor tv1 = new Televizor();
        Televizor tv2 = new Televizor("Diamant", 61.0, 520.0);

        tv1.setProducator("Sport");
        tv1.setPret(390.0);

        TelevizorColor tvColor1 = new TelevizorColor("Samsung", 138.0, 2499.99, "QLED", "4K UHD");
        TelevizorColor tvColor2 = new TelevizorColor("LG", 164.0, 4899.00, "OLED", "4K UHD");

        System.out.println("Instanțe Televizor");
        tv1.afiseazaProprietati();
        tv2.afiseazaProprietati();

        System.out.println("\nInstanțe TelevizorColor");
        tvColor1.afiseazaProprietati();
        tvColor2.afiseazaProprietati();
    }
}
