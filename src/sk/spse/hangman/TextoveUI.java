package sk.spse.hangman;

import java.util.Scanner;

public class TextoveUI {
    private Scanner scanner;

    public TextoveUI() {
        this.scanner = new Scanner(System.in);
    }

    public void vypisIntro() {
        System.out.println("---------------------");
        System.out.println("Vitaj v hre Obesenec!");
        System.out.println("---------------------");
    }

    public void vypisStavHry(Stav stav) {
        System.out.println("\nSlovo: " + stav.getSlovo());
        System.out.println("Ostava pokusov: " + stav.getOstavaPokusov());
    }

    public void vypisVysledokHry(Stav stav) {
        System.out.println("---------------------");
        if (stav.isVyhra()) {
            System.out.printf("Vyhral si! Uhadol si slovo \"%s\"\n", stav.getHadaneSlovo());
        } else {
            System.out.printf("Prehral si! Hadane slovo bolo \"%s\"\n", stav.getHadaneSlovo());
        }
        System.out.println("---------------------");
    }

    public void vypisVysledokHadania(char tip, boolean spravnyTip) {
        if (spravnyTip) {
            System.out.println("Uhadol si dalsi znak!");
        } else {
            System.out.printf("Bohuzial znak '%c' sa v hadanom slove nenachadza\n", tip);
        }
    }

    public char ziskajTip() {
        System.out.print("Hadaj pismeno: ");
        String input = scanner.nextLine();
        return input.charAt(0);
    }

    public String ziskajHadaneSlovo() {
        System.out.print("Zadaj slovo, ktore sa ma hadat: ");
        String hadaneSlovo = scanner.nextLine();
        System.out.println("\n\n\n\n\n\n\n\n\n\n");
        return hadaneSlovo;
    }
}
