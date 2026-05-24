package io.github.mr_jump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import io.github.mr_jump.MyGdxGame;
import io.github.mr_jump.GameResources;
import io.github.mr_jump.GameSettings;
import io.github.mr_jump.GameSession;
import io.github.mr_jump.GameState;
import io.github.mr_jump.objects.Player;
import io.github.mr_jump.objects.Stone;
import io.github.mr_jump.managers.StoneManager;
import io.github.mr_jump.managers.ScoreManager;

public class GameScreen extends ScreenAdapter {

    MyGdxGame myGdxGame;
    GameSession gameSession;
    Player player;
    StoneManager stoneManager;
    ScoreManager scoreManager;

    // UI
    OrthographicCamera camera;
    Viewport viewport;
    SpriteBatch batch;
    BitmapFont font;

    // Textures
    Texture backgroundTexture;
    Texture pauseButtonTexture;
    Texture gameOverTexture;
    Texture restartButtonTexture;

    // Game state
    boolean gameOver;
    boolean isPaused;

    // Button bounds
    Rectangle pauseButtonBounds;
    Rectangle restartButtonBounds;

    public GameScreen(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        gameSession = new GameSession();
        player = new Player();
        stoneManager = new StoneManager();
        scoreManager = new ScoreManager();

        camera = new OrthographicCamera();
        viewport = new FitViewport(GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT, camera);
        camera.position.set(GameSettings.SCREEN_WIDTH / 2, GameSettings.SCREEN_HEIGHT / 2, 0);
        batch = new SpriteBatch();

        // Загрузка текстур
        backgroundTexture = new Texture(GameResources.MENU_BG_IMG_PATH);
        pauseButtonTexture = new Texture(GameResources.PAUSE_BTN_IMG_PATH);
        gameOverTexture = new Texture(GameResources.GAMEOVER_IMG_PATH);
        restartButtonTexture = new Texture(GameResources.RESTART_BTN_IMG_PATH);

        font = new BitmapFont();
        font.getData().setScale(1.2f);

        // Кнопки
        pauseButtonBounds = new Rectangle(GameSettings.SCREEN_WIDTH - 80, GameSettings.SCREEN_HEIGHT - 60, 60, 60);
        restartButtonBounds = new Rectangle(GameSettings.SCREEN_WIDTH / 2 - 50, GameSettings.SCREEN_HEIGHT / 2 - 50, 100, 50);

        loadGameSettings();
    }

    private void loadGameSettings() {
        com.badlogic.gdx.Preferences preferences = Gdx.app.getPreferences("MrJumpSettings");
        int difficulty = preferences.getInteger("difficulty", 1);

        switch (difficulty) {
            case 0:
                StoneManager.setDifficulty(GameSettings.EASY_SPEED, GameSettings.EASY_SPAWN_DELAY);
                break;
            case 1:
                StoneManager.setDifficulty(GameSettings.MEDIUM_SPEED, GameSettings.MEDIUM_SPAWN_DELAY);
                break;
            case 2:
                StoneManager.setDifficulty(GameSettings.HARD_SPEED, GameSettings.HARD_SPAWN_DELAY);
                break;
        }
    }

    @Override
    public void show() {
        restartGame();
    }

    @Override
    public void render(float delta) {
        if (isPaused) return;

        handleInput();

        if (!gameOver && gameSession.state == GameState.PLAYING) {
            update(delta);
        }

        draw();
    }

    private void update(float delta) {
        player.update(delta);
        stoneManager.update(delta);

        if (stoneManager.checkCollision(player)) {
            gameOver = true;
            gameSession.endGame();

        }

        if (stoneManager.checkScore(player)) {
            scoreManager.addScore();
            gameSession.addScore(1);

        }
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);

            if (!gameOver) {
                if (pauseButtonBounds.contains(touchPos.x, touchPos.y)) {
                    isPaused = true;
                    gameSession.pauseGame();
                } else {
                    player.jump();
                }
            } else {
                if (restartButtonBounds.contains(touchPos.x, touchPos.y)) {
                    restartGame();
                }
            }
        }
    }

    private void draw() {
        ScreenUtils.clear(0.1f, 0.6f, 0.8f, 1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        // Фон
        batch.draw(backgroundTexture, 0, 0, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);

        // Игровые объекты
        player.draw(batch);
        stoneManager.draw(batch);

        // UI
        font.draw(batch, "Score: " + gameSession.getScore(), 20, GameSettings.SCREEN_HEIGHT - 20);
        font.draw(batch, "High Score: " + gameSession.getHighScore(), 20, GameSettings.SCREEN_HEIGHT - 50);
        font.draw(batch, "Tap to jump!", GameSettings.SCREEN_WIDTH - 150, GameSettings.SCREEN_HEIGHT - 20);

        // Кнопка паузы
        batch.draw(pauseButtonTexture, pauseButtonBounds.x, pauseButtonBounds.y, pauseButtonBounds.width, pauseButtonBounds.height);

        // Game Over
        if (gameOver) {
            batch.draw(gameOverTexture, GameSettings.SCREEN_WIDTH / 2 - 100, GameSettings.SCREEN_HEIGHT / 2 + 50, 200, 100);
            batch.draw(restartButtonTexture, restartButtonBounds.x, restartButtonBounds.y, restartButtonBounds.width, restartButtonBounds.height);
        }

        batch.end();
    }

    private void restartGame() {
        player.reset();
        stoneManager.reset();
        scoreManager.reset();
        gameSession.startGame();
        gameOver = false;
    }

    public void resumeFromPause() {
        isPaused = false;
        gameSession.resumeGame();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(GameSettings.SCREEN_WIDTH / 2, GameSettings.SCREEN_HEIGHT / 2, 0);
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        backgroundTexture.dispose();
        pauseButtonTexture.dispose();
        gameOverTexture.dispose();
        restartButtonTexture.dispose();
        player.dispose();
        stoneManager.dispose();
    }
}
