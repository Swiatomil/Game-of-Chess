package figure;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

abstract public class Figure {
    private static Image whiteImage;
    private static Image blackImage;
    private final boolean color; //0 white,1 black
    private final char symbol;
    void move(){}

    Figure(boolean color, char symbol){
        this.color=color;
        this.symbol=symbol;
    }

    public boolean isColor() {
        return color;
    }

    public Image getImage(int tileSize){
        if(color) return blackImage;
        else return whiteImage;

    };

    public char getSymbol() {
        return symbol;
    }

    protected static Image load(String path, int tileSize) {
        try {
            BufferedImage img = ImageIO.read(Pawn.class.getResourceAsStream(path));
            return img.getScaledInstance(tileSize, tileSize, Image.SCALE_SMOOTH);
        } catch (IOException | NullPointerException e) {
            System.err.println("Błąd ładowania: " + path);
            return null;
        }
    }
}
