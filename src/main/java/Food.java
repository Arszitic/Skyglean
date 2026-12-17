import javafx.scene.image.Image;
import zero.Actor;
import zero.SpriteAnimation;

public class Food extends Actor {
    private final double fallSpeed = 180;
    private final Image[] goodFoods;
    private final SpriteAnimation garlic;
    private boolean good = true;

    public Food(Image[] goodFoods, SpriteAnimation garlic, double canvasWidth) {
        super(0, 0);
        this.goodFoods = goodFoods;
        this.garlic = garlic;
        respawn(canvasWidth);
    }

    public boolean isGood() { return good; }

    public void respawn(double canvasWidth) {
        good = Math.random() < 0.7;
        if (good) {
            Image pick = goodFoods[(int) (Math.random() * goodFoods.length)];
            setImage(pick);
            setSize(pick.getWidth(), pick.getHeight());
        } else {
            setImage(garlic);
            setSize(48, 48);
        }
        setPosition(30 + Math.random() * (canvasWidth - 60), -30);
    }

    @Override protected void onUpdate(double seconds) {
        move(0, fallSpeed * seconds);
    }
}