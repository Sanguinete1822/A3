package pacotes;

import static pacotes.ClearConsole.*;
public class anim {
    public anim(){
    }
    String texto;
    static void animar(String texto) throws InterruptedException {
        char[] caracteres = texto.toCharArray();
        for (char carac:caracteres){
            System.out.print(carac);
            Thread.sleep(5);
        }
    }
    static void carreg() throws InterruptedException {
        char[] caracteres = {'/', '|', '\\','-',};
        for (char carac:caracteres){
            System.out.print("\rCarregando" + carac);
            Thread.sleep(50);
        }


    }
    static void Ak(){
        String arte = """

                  AHHE                         JJEA
                  JKJ                         JKKG
                FJIIIE       JJJ  JJJ  KK   AJKKKG
               AKI   KF      IIJ JKJ   GG   CJFFJJ
             AIKI    KJ     EIKJHJJ   JKH  EJA  AEE
        AIKKJKKIGCAACKKH    IKKKKJ    KK  JKKC ACKKE
   AAAFFIIKJKKKKJIIIJJKKH  IKIEEKJ   HKJ  JKHKKHKKHKC
            IKII     HKKH EKKE  KJJ HHH  JKJ       HHC
           FKK       BCKH DEE   EJJJ    JKKC        HHC
          FKKB        AHKH             ECJE           CA
         FFB            DII           AJ
                         DIH
""";

        StringBuilder resultado = new StringBuilder();

        for (char c : arte.toCharArray()) {

            switch (c) {
                case 'A' -> resultado.append(Cores.cinzaA);
                case 'B' -> resultado.append(Cores.cinzaB);
                case 'C' -> resultado.append(Cores.cinzaC);
                case 'D' -> resultado.append(Cores.cinzaD);
                case 'E' -> resultado.append(Cores.cinzaE);
                case 'F' -> resultado.append(Cores.cinzaF);
                case 'G' -> resultado.append(Cores.cinzaG);
                case 'H' -> resultado.append(Cores.cinzaH);
                case 'I' -> resultado.append(Cores.cinzaI);
                case 'J' -> resultado.append(Cores.cinzaJ);
                case 'K' -> resultado.append(Cores.cinzaK);
                default -> resultado.append(c);
            }

            if (c >= 'A' && c <= 'K') {
                resultado.append("█");
            }
        }

        System.out.println(resultado + Cores.reset);
    }
}
