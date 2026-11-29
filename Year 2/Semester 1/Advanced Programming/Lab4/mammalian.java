// 1.
// Implementaţi clasa Mamifer din cadrul exemplului de mai sus astfel:
//- scrieţi codul pentru implementarea metodei: public void
//MarcheazaTeritoriul(), în fiecare din clasele: Om, UnMembruAlGastii,
//Maimuta;
//-  încercaţi să apelaţi metoda: public void MarcheazaTeritoriul(), în cadrul claselor, şi din afara lor.



class mamifer{
    public void MarcheazaTeritoriul(){
        System.out.println("Mamiferul isi marcheaza teritoriul");
    }
}

class Om extends mamifer{
    @Override
    public void MarcheazaTeritoriul() {
        System.out.println("Omul isi marcheaza teritoriul construind un gard");
    }

    public void activitateOm(){
        System.out.println("Apel in cadrul clasei UnMembruGastii");
        MarcheazaTeritoriul();
    }
}

class UnMembruAlGastii extends Om {
    @Override
    public void MarcheazaTeritoriul() {
        System.out.println("Un membru al găștii își marchează teritoriul prin graffiti.");
    }
    
    public void activitateMembru() {
        System.out.print("[Apel în cadrul clasei UnMembruAlGastii] -> ");
        MarcheazaTeritoriul();
    }
}

class Maimuta extends mamifer{
    @Override
    public void MarcheazaTeritoriul(){
        System.out.println("Maimuta isi marcheaza teritoriul");
    }

    public void activitateMaimuta(){
        System.out.print("[Apel în cadrul clasei Maimuta] -> ");
        MarcheazaTeritoriul();
    }
}

public class Main {
    public static void main(String[] args) {
        mamifer mamifer = new mamifer();
        Om om = new Om();
        UnMembruAlGastii membru = new UnMembruAlGastii();
        Maimuta maimuta = new Maimuta();

        System.out.println("1. Apel din afara claselor");
        mamifer.MarcheazaTeritoriul();
        om.MarcheazaTeritoriul();
        membru.MarcheazaTeritoriul();
        maimuta.MarcheazaTeritoriul();

        System.out.println("\n2. Apel din interiorul claselor");
        om.activitateOm();
        membru.activitateMembru();
        maimuta.activitateMaimuta();

        System.out.println("\n3. Apel polimorfic");
        mamifer[] lista = { mamifer, om, membru, maimuta };
        for (mamifer m : lista) {
            m.MarcheazaTeritoriul();
        }
    }
}
