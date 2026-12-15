package figure;

import java.awt.Image;

public class King extends Figure{
    private static Image whiteImage = load("grafika/KI_P.png",60);
    private static Image blackImage = load("grafika/KI_P.png",60);

    public King(boolean color) {
        super(color,'K');

    }
}
