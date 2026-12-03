import fri.shapesge.*;

public class Policko {
    // Konštanty presne podľa UML
    public static final int POVODNA = 0;
    public static final int INVAZNA = 1;
    public static final int CESTA = 2;

    // Veľkosť jedného políčka v pixeloch (dohodni si s autorom HraciaPlocha)
    private static final int VELKOST = 20;

    private int stav;
    private int pociatocnyStav;
    private int buduciStav;
    private Stvorec stvorec;

    public Policko(int x, int y, int stav) {
        this.stav = stav;
        this.pociatocnyStav = stav;
        this.buduciStav = stav;

        // Vytvorenie a umiestnenie štvorca (x, y berieme ako indexy v mriežke 0..19)
        this.stvorec = new Stvorec();
        this.stvorec.zmenStranu(VELKOST - 1); // -1 px urobí jemnú mriežku medzi políčkami
        this.stvorec.posunVodorovne(x * VELKOST);
        this.stvorec.posunZvisle(y * VELKOST);
        
        this.aktualizujFarbu();
        this.stvorec.zobraz();
    }

    public void nastavPociatocny(int stav) {
        this.pociatocnyStav = stav;
        this.stav = stav;
        this.buduciStav = stav;
        this.aktualizujFarbu();
    }

    public void reset() {
        this.stav = this.pociatocnyStav;
        this.buduciStav = this.pociatocnyStav;
        this.aktualizujFarbu();
    }

    public void pripravKrok(int invazne, int cesty) {
        // Cesta ani už invázna rastlina sa v ďalšom kroku nemenia
        if (this.stav == CESTA || this.stav == INVAZNA) {
            this.buduciStav = this.stav;
            return;
        }

        // Tu je stav == POVODNA. Uprav podmienku presne podľa vášho zadania:
        // (Napr. ak sú pri ceste, šíri sa rýchlejšie alebo stačí menej inváznych susedov)
        if (cesty > 0 && invazne >= 1) {
            this.buduciStav = INVAZNA;
        } else if (invazne >= 2) {
            this.buduciStav = INVAZNA;
        } else {
            this.buduciStav = POVODNA;
        }
    }

    public void vykonajKrok() {
        if (this.stav != this.buduciStav) {
            this.stav = this.buduciStav;
            this.aktualizujFarbu();
        }
    }

    public boolean jeInvazne() {
        return this.stav == INVAZNA;
    }

    public boolean jeCesta() {
        return this.stav == CESTA;
    }

    private void aktualizujFarbu() {
        switch (this.stav) {
            case POVODNA:
                this.stvorec.zmenFarbu("green");
                break;
            case INVAZNA:
                this.stvorec.zmenFarbu("magenta"); // alebo "red" / "purple"
                break;
            case CESTA:
                this.stvorec.zmenFarbu("gray"); // alebo "yellow" / "brown"
                break;
        }
    }
}