import fri.shapesge.BlokTextu;

/**
 * Write a description of class Statistiky here.
 * 
 * @author (simon) 
 * @version (1,0)
 */
public class Statistiky {
    private BlokTextu text;

    public Statistiky(int x, int y) {
        this.text = new BlokTextu("");
        this.text.posunVodorovne(x);
        this.text.posunZvisle(y);
        this.text.zobraz();
    }

    public void zobraz(HraciaPlocha plocha) {
        String vypis = "Krok: " + plocha.getCisloKroku() + "\n"
                     + "Invazne: " + plocha.getPocetInvaznych() + "\n"
                     + "Cesty: " + plocha.getPocetCiest() + "\n"
                     + "Spolu policok: " + plocha.getPocetPolicok();
        this.text.zmenText(vypis);
    }
}