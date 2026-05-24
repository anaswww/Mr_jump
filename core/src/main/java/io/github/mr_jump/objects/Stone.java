package io.github.mr_jump.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

import io.github.mr_jump.GameResources;
import io.github.mr_jump.GameSettings;

public class Stone {
    private Texture texture;
    private float x;
    private float y;
    private float width;
    private float height;
    private Rectangle bounds;
    private boolean scored;
    private float speed;

    public Stone(float x, float speed) {
        this.texture = new Texture(GameResources.STONE_IMG_PATH);
        this.x = x;
        this.y = GameSettings.GROUND_Y;
        this.width = GameSettings.STONE_WIDTH;
        this.height = GameSettings.STONE_HEIGHT;
        this.speed = speed;
        this.bounds = new Rectangle(x, y, width, height);
        this.scored = false;
    }

    public void update(float delta) {
        x -= speed * delta;
        bounds.x = x;
    }

    public void draw(SpriteBatch batch) {
        batch.draw(texture, x, y, width, height);
    }

    public boolean isOffScreen() {
        return x + width < 0;
    }

    public Rectangle getBounds() {
        return bounds;
    }

    public float getX() {
        return x;
    }

    public float getWidth() {
        return width;
    }

    public boolean isScored() {
        return scored;
    }

    public void setScored(boolean scored) {
        this.scored = scored;
    }

    public void dispose() {
        if (texture != null) texture.dispose();
    }
}
