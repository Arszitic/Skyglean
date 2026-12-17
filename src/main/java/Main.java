import zero.Actor;
import zero.GameApp;
import zero.Key;
import zero.Color;
import javafx.scene.image.Image;

public class Main extends GameApp {
    private Monster monster;
    private Food food;
    private Actor background;
    private int score = 0;
    private final int CATCH_GOAL = 7;
    private final int SUSHI_POINTS = 10;
    private final int GARLIC_PENALTY = 5;
    private int catches = 0;
    private int sushiCaught = 0;
    private boolean levelComplete = false;


    @Override public void settings() {
        size(960, 600);
    }

    @Override public void setup() {
        var backgroundImage = loadImage("/Background.png");
        background = new Actor(backgroundImage, width() / 2.0, height() / 2.0);
        background.setSize(width(), height());

        var idleR = loadAnimation("/idle-left.png", 4, 1, 6);
        var idleL = loadAnimation("/idle-right.png", 4, 1, 6);
        var moveR = loadAnimation("/move-left.png", 5, 1, 10);
        var moveL = loadAnimation("/move-right.png", 5, 1, 10);
        monster = new Monster(idleR, idleL, moveR, moveL, width() / 2.0, height() - 80);

        Image[] goodFoods = {
            loadImage("/maki-roll.png"),
            loadImage("/onigiri-with-seaweed.png"),
            loadImage("/salmon-roll.png"),
            loadImage("/salmon-nigiri.png")
        };
        var garlicAnimation = loadAnimation("/garlic-sheet.png", 3, 1, 6);
        food = new Food(goodFoods, garlicAnimation, width());
    }

    @Override public void update(double seconds) {
        if (levelComplete) return;
        int direction = 0;
        if (keyDown(Key.LEFT)) direction--;
        if (keyDown(Key.RIGHT)) direction++;
        monster.steer(direction, seconds, width());

        food.update(seconds);
        monster.update(seconds);

        if (monster.catches(food)) {
            catches++;
            if (food.isGood()) {
                score += SUSHI_POINTS;
                sushiCaught++;
            } else {
                score -= GARLIC_PENALTY;
            }
            if (catches >= CATCH_GOAL) levelComplete = true;
            food.respawn(width());
        } else if (food.y() > height() + 30) {
            food.respawn(width());
        }
    }

    private int stars() {
        int max = CATCH_GOAL * SUSHI_POINTS;
        if (score >= max) return 3;
        if (score >= max * 2 / 3) return 2;
        if (score >= max / 3) return 1;
        return 0;
    }

    @Override public void draw() {
        background.draw(this);
        food.draw(this);
        monster.draw(this);
        fill(Color.rgb(20, 40, 80));
        textSize(36);
        text("Score: " + score, 30, 55);
        text("Caught: " + catches + " / " + CATCH_GOAL, 30, 100);

        if (levelComplete) {
        textSize(60);
        textCentered("Level complete!", width() / 2.0, height() / 2.0 - 40);
        textSize(40);
        textCentered("Sushi: " + sushiCaught + " / " + CATCH_GOAL, width() / 2.0, height() / 2.0 + 20);
        textCentered("Stars: " + stars() + " / 3", width() / 2.0, height() / 2.0 + 70);
        }
    }

    public static void main(String[] args) { launch(args); }
}
