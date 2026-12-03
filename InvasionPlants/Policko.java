import fri.shapesge.*;

public class Policko {
    public static final int POVODNA = 0;
    public static final int INVAZNA = 1;
    public static final int CESTA = 2;

    private Stvorec stvorec;
    private int stav;
    private int pociatocnyStav;
    private int novyStav;

    public Policko(int x, int y, int stav) {
        this.stav = stav;
        this.pociatocnyStav = stav;
        this.novyStav = stav;

        this.stvorec = new Stvorec();
        this.stvorec.zmenStranu(19); // štvorec 20x20 s 1px medzerou (overte si rozmer v tíme)
        this.stvorec.posunVodorovne(x);
        this.stvorec.posunZvisle(y);
        
        this.prekresli();
        this.stvorec.zobraz();
    }

    public void nastavPociatocny(int stav) {
        this.pociatocnyStav = stav;
        this.stav = stav;
        this.novyStav = stav;
        this.prekresli();
    }

    public void reset() {
        this.stav = this.pociatocnyStav;
        this.novyStav = this.pociatocnyStav;
        this.prekresli();
    }

    public void pripravKrok(int invazne, int cesty) {
        if (this.stav == CESTA) {
            this.novyStav = CESTA;
        } else if (this.stav == POVODNA) {
            if (invazne + cesty >= 4) {
                this.novyStav = INVAZNA;
            } else {
                this.novyStav = POVODNA;
            }
        } else if (this.stav == INVAZNA) {
            if (invazne + cesty <= 1) {
                this.novyStav = POVODNA;
            } else {
                this.novyStav = INVAZNA;
            }
        }
    }

    public void vykonajKrok() {
        this.stav = this.novyStav;
        this.prekresli();
    }

    public boolean jeInvazne() {
        return this.stav == INVAZNA;
    }

    public boolean jeCesta() {
        return this.stav == CESTA;
    }

    private void prekresli() {
        if (this.stav == POVODNA) {
            this.stvorec.zmenFarbu("green");
        } else if (this.stav == INVAZNA) {
            this.stvorec.zmenFarbu("red");
        } else if (this.stav == CESTA) {
            this.stvorec.zmenFarbu("gray");
        }
    }
}