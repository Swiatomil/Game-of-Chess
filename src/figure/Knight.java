package figure;

import java.awt.*;

public class Knight extends Figure{
    private static Image whiteImage = load("grafika/KN_P.png",60);
    private static Image blackImage = load("grafika/KN_P.png",60);
    public Knight(boolean color){
        super(color,'N');

    }
}
