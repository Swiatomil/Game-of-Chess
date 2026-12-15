package figure;

import java.awt.*;

public class Queen extends Figure{
    private static Image whiteImage = load("grafika/Q_P.png",60);
    private static Image blackImage = load("grafika/Q_P.png",60);
    public Queen(boolean color){
        super(color,'Q');

    }
}
