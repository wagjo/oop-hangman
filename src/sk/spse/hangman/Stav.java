package sk.spse.hangman;

import java.util.Arrays;

public class Stav {
    private boolean vyhra;
    private int ostavaPokusov;
    private String hadaneSlovo;
    private char[] uhadnuteZnaky;

    public Stav(Slovnik slovnik, int pokusy) {
        this.ostavaPokusov = pokusy;
        this.hadaneSlovo = slovnik.getSlovo();
        this.uhadnuteZnaky = new char[hadaneSlovo.length()];
        Arrays.fill(uhadnuteZnaky, '_');
        this.vyhra = false;
    }

    public boolean isGameOver() {
        return ostavaPokusov < 1 || vyhra;
    }

    public boolean isVyhra() {
        return vyhra;
    }

    public int getOstavaPokusov() {
        return ostavaPokusov;
    }

    public String getHadaneSlovo() {
        if (!isGameOver()) {
            throw new IllegalStateException("Este sa nevzdavaj!");
        }
        return hadaneSlovo;
    }

    public String getSlovo() {
        return String.valueOf(uhadnuteZnaky);
    }

    public boolean hadaj(char tip) {
        boolean spravnyTip = false;

        for (int i = 0; i < hadaneSlovo.length(); i++) {
            if (Character.toLowerCase(hadaneSlovo.charAt(i)) == Character.toLowerCase(tip)) {
                uhadnuteZnaky[i] = hadaneSlovo.charAt(i);
                spravnyTip = true;
            }
        }

        if (!spravnyTip) {
            ostavaPokusov--;
        }

        if (getSlovo().equals(hadaneSlovo)) {
            vyhra = true;
        }

        return spravnyTip;
    }
}
