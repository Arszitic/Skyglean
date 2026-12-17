import zero.Actor;
import zero.Collisions;
import zero.SpriteAnimation;

public class Monster extends Actor {
    private final double speed = 390;
    private final SpriteAnimation idleRight, idleLeft, moveRight, moveLeft;
    private boolean facingRight = true;
    private boolean moving = false;

    public Monster(SpriteAnimation idleRight, SpriteAnimation idleLeft,
                  SpriteAnimation moveRight, SpriteAnimation moveLeft,
                  double x, double y) {
        super(idleRight, x, y);
        this.idleRight = idleRight;
        this.idleLeft = idleLeft;
        this.moveRight = moveRight;
        this.moveLeft = moveLeft;
    }

    public void steer(int direction, double seconds, double canvasWidth) {
        move(direction * speed * seconds, 0);
        double half = width() / 2;
        setPosition(Math.max(half, Math.min(x(), canvasWidth - half)), y());

        boolean nowMoving = direction != 0;
        boolean nowRight = direction == 0 ? facingRight : direction > 0;
        if (nowMoving != moving || nowRight != facingRight) {
            moving = nowMoving;
            facingRight = nowRight;
            if (moving) setImage(facingRight ? moveRight : moveLeft);
            else setImage(facingRight ? idleRight : idleLeft);
        }
    }

    public boolean catches(Actor food) {
        return Collisions.rectHitsRect(
            x() - 42, y() - 44, 84, 56,
            food.x() - food.width() / 2, food.y() - food.height() / 2,
            food.width(), food.height());
    }
}