package figure;
import java.awt.Image;

public class Bishop extends Figure {
    private static Image whiteImage = load("grafika/B_P.png",60);
    private static Image blackImage = load("grafika/B_P.png",60);
    public Bishop(boolean color) {
        super(color,'B');

    }
}
