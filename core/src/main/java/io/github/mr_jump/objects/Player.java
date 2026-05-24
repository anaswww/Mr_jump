package io.github.mr_jump.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

import io.github.mr_jump.GameResources;
import io.github.mr_jump.GameSettings;

public class Player {
    private Texture texture;
    private Rectangle bounds;
    private float y;
    private float velocityY;
    private boolean isJumping;
    private float x; // фиксированная позиция по горизонтали

    public Player() {
        texture = new Texture(GameResources.PLAYER_IMG_PATH);
        this.x = 100; // игрок всегда на одной позиции по X
        this.y = GameSettings.GROUND_Y;
        this.bounds = new Rectangle(x, y, GameSettings.PLAYER_SIZE, GameSettings.PLAYER_SIZE);
        this.velocityY = 0;
        this.isJumping = false;
    }

    public void update(float delta) {
        if (isJumping) {
            velocityY += GameSettings.GRAVITY * delta;
            y += velocityY * delta;

            if (y <= GameSettings.GROUND_Y) {
                y = GameSettings.GROUND_Y;
                velocityY = 0;
                isJumping = false;
            }

            bounds.y = y;
        }
    }

    public void jump() {
        if (!isJumping) {
            velocityY = GameSettings.JUMP_FORCE;
            isJumping = true;
        }
    }

    public void draw(SpriteBatch batch) {
        batch.draw(texture, bounds.x, bounds.y, bounds.width, bounds.height);
    }

    public Rectangle getBounds() {
        return bounds;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public boolean isJumping() {
        return isJumping;
    }

    public void reset() {
        y = GameSettings.GROUND_Y;
        velocityY = 0;
        isJumping = false;
        bounds.y = y;
    }

    public void dispose() {
        if (texture != null) texture.dispose();
    }
}
