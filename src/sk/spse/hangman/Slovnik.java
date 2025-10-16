package sk.spse.hangman;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import java.util.Scanner;

public class Slovnik {
    private final String kategoria;
    private final String[] slova;
    private final Random rand = new Random();

    public Slovnik(String kategoria, String[] slova) {
        this.kategoria = kategoria;
        this.slova = slova;
    }

    public static Slovnik fromFile(String kategoria, String nazov) {
        try {
            Path subor = Path.of(nazov);
            String text = Files.readString(subor);
            String[] slova = text.split("\n");
            return new Slovnik(kategoria, slova);
        } catch (IOException e) {
            throw new RuntimeException("Nepodarilo sa nacitat so suboru", e);
        }
    }

    public static Slovnik fromUrl(String kategoria, String url) {
        try (Scanner sc = new Scanner(new URL(url).openStream())) {
            String text = sc.useDelimiter("\\A").next();
            String[] slova = text.split("\n");
            return new Slovnik(kategoria, slova);
        } catch (Exception e) {
            throw new RuntimeException("Nepodarilo sa nacitat slovnik", e);
        }
    }

    public Slovnik() {
        TextoveUI ui = new TextoveUI();
        String kategoria = ui.ziskajKategoriu();
        String[] slova = ui.ziskajSlova();
        this.kategoria = kategoria;
        this.slova = slova;
    }

    public String getKategoria() {
        return kategoria;
    }

    public int getSize() {
        return slova.length;
    }

    public String getSlovo() {
        int idx = rand.nextInt(slova.length);
        return slova[idx];
    }
}
