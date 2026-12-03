import java.util.Random;

/**
 * Hracia plocha: mriezka 20 x 20 policok a logika jedneho kroku simulacie.
 */
public class HraciaPlocha {
    private static final int ROZMER = 20;           // pocet riadkov aj stlpcov
    private static final double HUSTOTA = 0.2;      // sanca, ze policko je na zaciatku invazne
    private static final int VELKOST_POLICKA = 20;  // vzdialenost medzi polickami v pixeloch

    private Policko[][] policka;
    private int cisloKroku;

    public HraciaPlocha() {
        this.policka = new Policko[ROZMER][ROZMER];
        // vytvorime vsetky policka (zatial vsetky povodne)
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
                int x = stlpec * VELKOST_POLICKA;
                int y = riadok * VELKOST_POLICKA;
                this.policka[riadok][stlpec] = new Policko(x, y, Policko.POVODNA);
            }
        }
        this.novaMapa();
    }

    /**
     * Nahodne nastavi zaciatocny stav vsetkych policok a prida cesty.
     */
    public void novaMapa() {
        Random nahoda = new Random();

        // invazne a povodne policka
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
                if (nahoda.nextDouble() < HUSTOTA) {
                    this.policka[riadok][stlpec].nastavPociatocny(Policko.INVAZNA);
                } else {
                    this.policka[riadok][stlpec].nastavPociatocny(Policko.POVODNA);
                }
            }
        }

        // jedna vodorovna cesta (nahodny riadok, nie uplne pri okraji)
        int cestaRiadok = 3 + nahoda.nextInt(ROZMER - 6);
        for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
            this.policka[cestaRiadok][stlpec].nastavPociatocny(Policko.CESTA);
        }

        // jedna zvisla cesta (nahodny stlpec)
        int cestaStlpec = 3 + nahoda.nextInt(ROZMER - 6);
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            this.policka[riadok][cestaStlpec].nastavPociatocny(Policko.CESTA);
        }

        this.cisloKroku = 0;
    }

    /**
     * Vrati vsetky policka na zaciatocny stav tej istej mapy.
     */
    public void reset() {
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
                this.policka[riadok][stlpec].reset();
            }
        }
        this.cisloKroku = 0;
    }

    /**
     * Jeden krok simulacie. Zmeny sa robia naraz, preto ma dve fazy.
     */
    public void dalsiKrok() {
        // 1. faza: kazde policko si len pripravi novy stav
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
                int invazne = this.spocitajSusedov(riadok, stlpec, false);
                int cesty = this.spocitajSusedov(riadok, stlpec, true);
                this.policka[riadok][stlpec].pripravKrok(invazne, cesty);
            }
        }

        // 2. faza: vsetky policka naraz prepisu stav
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
                this.policka[riadok][stlpec].vykonajKrok();
            }
        }

        this.cisloKroku++;
    }

    public int getCisloKroku() {
        return this.cisloKroku;
    }

    public int getPocetInvaznych() {
        int pocet = 0;
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
                if (this.policka[riadok][stlpec].jeInvazne()) {
                    pocet++;
                }
            }
        }
        return pocet;
    }

    public int getPocetCiest() {
        int pocet = 0;
        for (int riadok = 0; riadok < ROZMER; riadok++) {
            for (int stlpec = 0; stlpec < ROZMER; stlpec++) {
                if (this.policka[riadok][stlpec].jeCesta()) {
                    pocet++;
                }
            }
        }
        return pocet;
    }

    public int getPocetPolicok() {
        return ROZMER * ROZMER;
    }

    /**
     * Spocita susedov policka na riadku r a stlpci s (najviac 8).
     * hladamCestu == true pocita cesty, false pocita invazne policka.
     */
    private int spocitajSusedov(int r, int s, boolean hladamCestu) {
        int pocet = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int ds = -1; ds <= 1; ds++) {
                if (dr == 0 && ds == 0) {
                    continue;   // samotne policko nie je svoj sused
                }
                int sr = r + dr;
                int ss = s + ds;
                boolean jeNaPlocha = sr >= 0 && sr < ROZMER && ss >= 0 && ss < ROZMER;
                if (jeNaPlocha) {
                    Policko sused = this.policka[sr][ss];
                    if (hladamCestu && sused.jeCesta()) {
                        pocet++;
                    } else if (!hladamCestu && sused.jeInvazne()) {
                        pocet++;
                    }
                }
            }
        }
        return pocet;
    }
}