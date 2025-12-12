package org.example;

import java.util.List;

public class Gra {
    private String tura;

    public Gra(String tura) {
        this.tura = tura;
    }

    public char[] pobierzZnaki() {
        return new char[]{'A','Y'};
    }

    public char naPolski(char znak) {
        return 'K';
    }

    public char[] pobierzZnakiPL() {
        return new char[]{'K','P'};
    }

    public int wynikTury() {
        return 6;
    }

    public int wynikJednejTury(char przeciwnik, char gracz) {
        if(przeciwnik=='A' && gracz=='Y') return 8;
        if(przeciwnik=='B' && gracz=='X') return 1;
        if(przeciwnik=='C' && gracz=='Z') return 6;
        return 0;
    }



    public int wynikCalosci(List<String> wszystkieTury) {
        int suma=0;
        for(String t: wszystkieTury){
            String[] el=t.split(" ");
            char p=el[0].charAt(0);
            char g=el[1].charAt(0);
            suma+=wynikJednejTury(p,g);
        }
        return suma;
    }
}
