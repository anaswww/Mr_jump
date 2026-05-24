package io.github.mr_jump.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.ScreenAdapter;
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

public class SettingScreen extends ScreenAdapter {

    MyGdxGame myGdxGame;
    OrthographicCamera camera;
    Viewport viewport;
    SpriteBatch batch;
    BitmapFont font;

    Texture backgroundTexture;
    Texture backButtonTexture;
    Texture soundOnTexture;
    Texture soundOffTexture;
    Texture easyButtonTexture;
    Texture mediumButtonTexture;
    Texture hardButtonTexture;

    Rectangle backButtonBounds;
    Rectangle soundButtonBounds;
    Rectangle easyButtonBounds;
    Rectangle mediumButtonBounds;
    Rectangle hardButtonBounds;

    boolean soundEnabled;
    int difficulty; // 0-easy, 1-medium, 2-hard
    Preferences preferences;

    public SettingScreen(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        camera = new OrthographicCamera();
        viewport = new FitViewport(GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT, camera);
        camera.position.set(GameSettings.SCREEN_WIDTH / 2, GameSettings.SCREEN_HEIGHT / 2, 0);
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(1.2f);

        preferences = Gdx.app.getPreferences("MrJumpSettings");
        loadSettings();

        backgroundTexture = new Texture(GameResources.MENU_BG_IMG_PATH);
        backButtonTexture = new Texture(GameResources.BACK_BTN_IMG_PATH);
        soundOnTexture = new Texture(GameResources.SOUND_ON_IMG_PATH);
        soundOffTexture = new Texture(GameResources.SOUND_OFF_IMG_PATH);
        easyButtonTexture = new Texture(GameResources.EASY_BTN_IMG_PATH);
        mediumButtonTexture = new Texture(GameResources.MEDIUM_BTN_IMG_PATH);
        hardButtonTexture = new Texture(GameResources.HARD_BTN_IMG_PATH);

        backButtonBounds = new Rectangle(50, GameSettings.SCREEN_HEIGHT - 80, 80, 60);
        soundButtonBounds = new Rectangle(GameSettings.SCREEN_WIDTH / 2 - 100, 300, 200, 80);
        easyButtonBounds = new Rectangle(GameSettings.SCREEN_WIDTH / 2 - 220, 180, 120, 60);
        mediumButtonBounds = new Rectangle(GameSettings.SCREEN_WIDTH / 2 - 60, 180, 120, 60);
        hardButtonBounds = new Rectangle(GameSettings.SCREEN_WIDTH / 2 + 100, 180, 120, 60);
    }

    private void loadSettings() {
        soundEnabled = preferences.getBoolean("soundEnabled", true);
        difficulty = preferences.getInteger("difficulty", 1);
    }

    private void saveSettings() {
        preferences.putBoolean("soundEnabled", soundEnabled);
        preferences.putInteger("difficulty", difficulty);
        preferences.flush();

    }

    @Override
    public void render(float delta) {
        handleInput();
        draw();
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);

            if (backButtonBounds.contains(touchPos.x, touchPos.y)) {

            }

            if (soundButtonBounds.contains(touchPos.x, touchPos.y)) {
                soundEnabled = !soundEnabled;
                saveSettings();

            }

            if (easyButtonBounds.contains(touchPos.x, touchPos.y)) {
                difficulty = 0;
                saveSettings();
            }

            if (mediumButtonBounds.contains(touchPos.x, touchPos.y)) {
                difficulty = 1;
                saveSettings();

            }

            if (hardButtonBounds.contains(touchPos.x, touchPos.y)) {
                difficulty = 2;
                saveSettings();

            }
        }
    }

    private void draw() {
        ScreenUtils.clear(0.1f, 0.6f, 0.8f, 1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(backgroundTexture, 0, 0, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);

        font.draw(batch, "SETTINGS", GameSettings.SCREEN_WIDTH / 2 - 60, GameSettings.SCREEN_HEIGHT - 100);
        font.draw(batch, "Sound:", GameSettings.SCREEN_WIDTH / 2 - 180, 345);
        font.draw(batch, "Difficulty:", GameSettings.SCREEN_WIDTH / 2 - 180, 225);

        batch.draw(backButtonTexture, backButtonBounds.x, backButtonBounds.y, backButtonBounds.width, backButtonBounds.height);

        // Sound button
        Texture soundTexture = soundEnabled ? soundOnTexture : soundOffTexture;
        batch.draw(soundTexture, soundButtonBounds.x, soundButtonBounds.y, soundButtonBounds.width, soundButtonBounds.height);

        // Difficulty buttons
        batch.draw(easyButtonTexture, easyButtonBounds.x, easyButtonBounds.y, easyButtonBounds.width, easyButtonBounds.height);
        batch.draw(mediumButtonTexture, mediumButtonBounds.x, mediumButtonBounds.y, mediumButtonBounds.width, mediumButtonBounds.height);
        batch.draw(hardButtonTexture, hardButtonBounds.x, hardButtonBounds.y, hardButtonBounds.width, hardButtonBounds.height);

        // Highlight selected difficulty
        if (difficulty == 0) {
            batch.draw(easyButtonTexture, easyButtonBounds.x - 5, easyButtonBounds.y - 5, easyButtonBounds.width + 10, easyButtonBounds.height + 10);
        } else if (difficulty == 1) {
            batch.draw(mediumButtonTexture, mediumButtonBounds.x - 5, mediumButtonBounds.y - 5, mediumButtonBounds.width + 10, mediumButtonBounds.height + 10);
        } else if (difficulty == 2) {
            batch.draw(hardButtonTexture, hardButtonBounds.x - 5, hardButtonBounds.y - 5, hardButtonBounds.width + 10, hardButtonBounds.height + 10);
        }

        batch.end();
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
        backButtonTexture.dispose();
        soundOnTexture.dispose();
        soundOffTexture.dispose();
        easyButtonTexture.dispose();
        mediumButtonTexture.dispose();
        hardButtonTexture.dispose();
    }
}
