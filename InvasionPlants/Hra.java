import fri.shapesge.Manazer;

public class Hra {
    private HraciaPlocha plocha;
    private Statistiky statistiky;
    private Tlacidlo[] tlacidla;
    private boolean bezi;

    public Hra() {
        this.plocha = new HraciaPlocha();
        this.statistiky = new Statistiky(420, 30);

        this.tlacidla = new Tlacidlo[5];
        this.tlacidla[0] = new Tlacidlo("Nová hra", 420, 150);
        this.tlacidla[1] = new Tlacidlo("Spustiť", 420, 195);
        this.tlacidla[2] = new Tlacidlo("Pauza", 420, 240);
        this.tlacidla[3] = new Tlacidlo("Ďalší krok", 420, 285);
        this.tlacidla[4] = new Tlacidlo("Reset", 420, 330);

        this.bezi = false;
        this.obnovStatistiky();

        Manazer manazer = new Manazer();
        manazer.spravujObjekt(this);
    }

    public void vyberSuradnice(int x, int y) {
        if (this.tlacidla[0].jeKliknute(x, y)) {
            this.plocha.novaMapa();
            this.bezi = false;
            this.obnovStatistiky();
        } else if (this.tlacidla[1].jeKliknute(x, y)) {
            this.bezi = true;
        } else if (this.tlacidla[2].jeKliknute(x, y)) {
            this.bezi = false;
        } else if (this.tlacidla[3].jeKliknute(x, y)) {
            this.krok();
        } else if (this.tlacidla[4].jeKliknute(x, y)) {
            this.plocha.reset();
            this.bezi = false;
            this.obnovStatistiky();
        }
    }

    public void tik() {
        if (this.bezi) {
            this.krok();
        }
    }

    private void krok() {
        this.plocha.dalsiKrok();
        this.obnovStatistiky();
    }

    private void obnovStatistiky() {
        this.statistiky.zobraz(this.plocha);
    }
}