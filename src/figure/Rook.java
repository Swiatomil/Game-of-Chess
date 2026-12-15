package figure;

import java.awt.*;

public class Rook extends Figure {
    private static Image whiteImage = load("grafika/R_P.png",60);
    private static Image blackImage = load("grafika/R_P.png",60);
    public Rook(boolean color){
        super(color,'R');

    }
}
