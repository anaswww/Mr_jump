package io.github.mr_jump;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public class GameSession {
    public GameState state;
    private int score;
    private int highScore;
    private Preferences preferences;

    public GameSession() {
        preferences = Gdx.app.getPreferences("MrJumpScores");
        highScore = preferences.getInteger("highScore", 0);
        state = GameState.PLAYING;
        score = 0;
    }

    public void startGame() {
        state = GameState.PLAYING;
        score = 0;
    }

    public void pauseGame() {
        state = GameState.PAUSED;
    }

    public void resumeGame() {
        state = GameState.PLAYING;
    }

    public void endGame() {
        state = GameState.ENDED;
        if (score > highScore) {
            highScore = score;
            preferences.putInteger("highScore", highScore);
            preferences.flush();
        }
    }

    public void updateScore(int newScore) {
        this.score = newScore;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public int getScore() {
        return score;
    }

    public int getHighScore() {
        return highScore;
    }
}
