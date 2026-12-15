package figure;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Pawn extends Figure{
    private static Image whiteImage = load("grafika/W_P.png",60);
    private static Image blackImage = load("grafika/B_P.png",60);
    public Pawn(boolean color){
        super(color,'P');
    }





}
