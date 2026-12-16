import zero.Actor;
import zero.Color;

public class Food extends Actor {
    private final double fallSpeed = 180;

    public Food(double x, double y) {
        super(x, y);
        setSize(45, 45);
    }

    @Override protected void onUpdate(double seconds) {
        move(0, fallSpeed * seconds);
    }

    @Override public void draw() {
        fill(Color.rgb(37, 221, 56));
        rect(-width() / 2, -height() / 2, width(), height());
    }
}