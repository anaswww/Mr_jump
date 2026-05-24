package io.github.mr_jump.managers;

import java.util.ArrayList;
import java.util.Iterator;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

import io.github.mr_jump.GameSettings;
import io.github.mr_jump.objects.Player;
import io.github.mr_jump.objects.Stone;

public class StoneManager {
    private ArrayList<Stone> stones;
    private float spawnTimer;
    private float lastStoneX;

    private static float stoneSpeed = GameSettings.STONE_SPEED;
    private static float spawnDelay = GameSettings.STONE_SPAWN_DELAY;

    public StoneManager() {
        stones = new ArrayList<>();
        spawnTimer = 0;
        lastStoneX = GameSettings.SCREEN_WIDTH;

        // Создаем начальные камни
        for (int i = 0; i < 3; i++) {
            spawnStone();
        }
    }

    private void spawnStone() {
        float newX = lastStoneX + GameSettings.STONE_SPACING;
        Stone stone = new Stone(newX, stoneSpeed);
        stones.add(stone);
        lastStoneX = newX;
    }

    public void update(float delta) {
        spawnTimer += delta;
        if (spawnTimer >= spawnDelay) {
            spawnStone();
            spawnTimer = 0;
        }

        Iterator<Stone> iterator = stones.iterator();
        while (iterator.hasNext()) {
            Stone stone = iterator.next();
            stone.update(delta);
            if (stone.isOffScreen()) {
                stone.dispose();
                iterator.remove();
            }
        }
    }

    public boolean checkCollision(Player player) {
        Rectangle playerBounds = player.getBounds();
        boolean onStone = false;

        for (Stone stone : stones) {
            if (stone.getBounds().overlaps(playerBounds)) {
                // Игрок сверху камня (стоит на нем)
                if (playerBounds.y + playerBounds.height - 5 <= stone.getBounds().y + stone.getBounds().height &&
                    playerBounds.y + playerBounds.height >= stone.getBounds().y) {
                    onStone = true;
                    // Ставим игрока точно на камень
                    float newY = stone.getBounds().y + stone.getBounds().height;
                    if (player.getY() > newY) {
                        // Искусственно ставим на камень (но Player сам скорректирует через гравитацию)
                    }
                } else {
                    // Столкновение сбоку или сверху - смерть
                    return true;
                }
            }
        }

        // Если игрок не на камне и не в прыжке - падение
        if (!onStone && !player.isJumping() && player.getY() > GameSettings.GROUND_Y + 5) {
            return true;
        }

        return false;
    }

    public boolean checkScore(Player player) {
        for (Stone stone : stones) {
            if (!stone.isScored() && stone.getX() + stone.getWidth() < player.getX()) {
                stone.setScored(true);
                return true;
            }
        }
        return false;
    }

    public void draw(SpriteBatch batch) {
        for (Stone stone : stones) {
            stone.draw(batch);
        }
    }

    public static void setDifficulty(float speed, float delay) {
        stoneSpeed = speed;
        spawnDelay = delay;
    }

    public void reset() {
        for (Stone stone : stones) {
            stone.dispose();
        }
        stones.clear();
        spawnTimer = 0;
        lastStoneX = GameSettings.SCREEN_WIDTH;

        for (int i = 0; i < 3; i++) {
            spawnStone();
        }
    }

    public void dispose() {
        for (Stone stone : stones) {
            stone.dispose();
        }
        stones.clear();
    }
}
