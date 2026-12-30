package CricBuzz.models;

public class Innning {
    private String currentOver;
    private String currentBall;
    private String currentunRate;
    private String currentScore;
    private String wickets;

    public String getCurrentOver() {
        return currentOver;
    }

    public void setCurrentOver(String currentOver) {
        this.currentOver = currentOver;
    }

    public String getCurrentBall() {
        return currentBall;
    }

    public void setCurrentBall(String currentBall) {
        this.currentBall = currentBall;
    }

    public String getCurrentunRate() {
        return currentunRate;
    }

    public void setCurrentunRate(String currentunRate) {
        this.currentunRate = currentunRate;
    }

    public String getCurrentScore() {
        return currentScore;
    }

    public void setCurrentScore(String currentScore) {
        this.currentScore = currentScore;
    }

    public String getWickets() {
        return wickets;
    }

    public void setWickets(String wickets) {
        this.wickets = wickets;
    }
}
