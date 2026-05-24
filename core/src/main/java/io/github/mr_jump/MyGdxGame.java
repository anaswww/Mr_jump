package io.github.mr_jump;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;

import io.github.mr_jump.screens.GameScreen;
import io.github.mr_jump.screens.SettingScreen;

public class MyGdxGame extends Game {

    public BitmapFont largeWhiteFont;
    public BitmapFont commonWhiteFont;
    public BitmapFont commonBlackFont;

    public Vector3 touch;
    public SpriteBatch batch;
    public OrthographicCamera camera;


    public GameScreen gameScreen;

    public SettingScreen settingsScreen;


    @Override
    public void create() {

        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
        

        gameScreen = new GameScreen(this);
        
        settingsScreen = new SettingScreen(this);

        setScreen();
    }

    private void setScreen() {
    }

    @Override
    public void dispose() {
        batch.dispose();
        largeWhiteFont.dispose();
        commonWhiteFont.dispose();
        commonBlackFont.dispose();
        

        gameScreen.dispose();
        settingsScreen.dispose();
    }
}
