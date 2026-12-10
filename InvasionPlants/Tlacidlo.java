import fri.shapesge.BlokTextu;
import fri.shapesge.Obdlznik;

public class Tlacidlo {
    private int x;
    private int y;
    private int sirka;
    private int vyska;
    private Obdlznik pozadie;
    private BlokTextu napis;

    public Tlacidlo(String text, int x, int y) {
        this.x = x;
        this.y = y;
        this.sirka = 120;
        this.vyska = 35;


        this.pozadie = new Obdlznik();
        this.pozadie.zmenStrany(this.sirka, this.vyska);
        this.pozadie.posunVodorovne(-60 + x);
        this.pozadie.posunZvisle(-50 + y);
        this.pozadie.zmenFarbu("#D3D3D3");
        this.pozadie.zobraz();

        this.napis = new BlokTextu(text);
        this.napis.posunVodorovne(x + 15);
        this.napis.posunZvisle(y + 4);
        this.napis.zobraz();
    }

    public boolean jeKliknute(int mx, int my) {
        return mx >= this.x && mx <= this.x + this.sirka
            && my >= this.y && my <= this.y + this.vyska;
    }
}