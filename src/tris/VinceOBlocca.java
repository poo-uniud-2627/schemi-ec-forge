// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Segno segno = partita.getTurno();

        // 1. una mossa che vince la partita
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)
                                && vincePartita(partita, rg, cg, r, c, segno)) {
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        // 2. una mossa che vince un tris piccolo
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)
                                && vinceTrisPiccolo(partita, rg, cg, r, c, segno)) {
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        // 3. una mossa che blocca l'avversario
        Segno avversario = segno.altro();
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)
                                && vinceTrisPiccolo(partita, rg, cg, r, c, avversario)) {
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        // 4. una mossa valida qualunque
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) {
                            return new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        throw new IllegalStateException("nessuna mossa valida: la partita è finita");
    }




    // METODI AUSILIARI
    private boolean vinceTrisPiccolo(UltimateTris partita, int rg, int cg,
                                 int r, int c, Segno segno) {
    Griglia<Segno> piccola = new Griglia<>(3, 3);
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            Segno s = partita.get(rg, cg, i, j);
            if (s != null) {
                piccola.metti(i, j, s);
            }
        }
    }
    piccola.metti(r, c, segno);
    return piccola.tris() == segno;
    }

    private boolean vincePartita(UltimateTris partita, int rg, int cg,
                                int r, int c, Segno segno) {
        if (!vinceTrisPiccolo(partita, rg, cg, r, c, segno)) {
            return false;
        }

        Griglia<Segno> grande = new Griglia<>(3, 3);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Segno v = partita.getVincitore(i, j);
                if (v != null) {
                    grande.metti(i, j, v);
                }
            }
        }

        grande.metti(rg, cg, segno);
        return grande.tris() == segno;
    }




}
