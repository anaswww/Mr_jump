package io.github.mr_jump;

public class GameSettings {
    // Screen dimensions
    public static final int SCREEN_WIDTH = 800;
    public static final int SCREEN_HEIGHT = 480;

    // Physics settings
    public static final float STEP_TIME = 1f / 60f;
    public static final int VELOCITY_ITERATIONS = 6;
    public static final int POSITION_ITERATIONS = 2;

    // Game settings
    public static final float GRAVITY = -800f;
    public static final float JUMP_FORCE = 400f;
    public static final float GROUND_Y = 50f;
    public static final float PLAYER_SIZE = 40f;
    public static final float STONE_WIDTH = 50f;
    public static final float STONE_HEIGHT = 20f;
    public static final float STONE_SPEED = 150f;
    public static final float STONE_SPAWN_DELAY = 1.5f;
    public static final float STONE_SPACING = 200f;

    // Difficulty settings
    public static final float EASY_SPEED = 100f;
    public static final float EASY_SPAWN_DELAY = 2.0f;
    public static final float MEDIUM_SPEED = 150f;
    public static final float MEDIUM_SPAWN_DELAY = 1.5f;
    public static final float HARD_SPEED = 200f;
    public static final float HARD_SPAWN_DELAY = 1.0f;
}
