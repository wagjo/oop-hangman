package sk.spse.hangman;

public class Hra {

    public static Slovnik getSlovnikJedal() {
        String[] slova = {"polievka", "ratatouille", "kebab", "surstromming", "hamburger"};
        Slovnik slovnik = new Slovnik("jedla", slova);
        return slovnik;
    }

    public static Slovnik getSlovnikZvierat() {
        Slovnik slovnik = Slovnik.fromFile("zvierata", "assets/zvierata.txt");
        return slovnik;
    }

    public static Slovnik getSlovnikVeci() {
        Slovnik slovnik = Slovnik.fromUrl("veci", "https://oop.wagjo.com/assets/veci.txt");
        return slovnik;
    }

    public static Slovnik getSlovnikCustom() {
        Slovnik slovnik = new Slovnik();
        return slovnik;
    }

    public static void novaTextovaHra() {
        TextoveUI ui = new TextoveUI();
        ui.vypisIntro();

        // Slovnik slovnik = getSlovnikJedal();
        // Slovnik slovnik = getSlovnikZvierat();
        // Slovnik slovnik = getSlovnikVeci();
         Slovnik slovnik = getSlovnikCustom();

        ui.vypisIntroSlovnika(slovnik);

        Stav stav = new Stav(slovnik, 5);

        while(!stav.isGameOver()) {
            ui.vypisStavHry(stav);
            char tip = ui.ziskajTip();
            boolean spravnyTip = stav.hadaj(tip);
            ui.vypisVysledokHadania(tip, spravnyTip);
        }

        ui.vypisVysledokHry(stav);
    }

    public static void main(String[] args) {
        novaTextovaHra();
    }
}
