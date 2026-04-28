package com.es.gs.model;

import java.util.List;

public class GameState {

    private List<Point> snake;
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean won;
    private int boardWidth;
    private int boardHeight;

    public GameState() {}

    public GameState(List<Point> snake, Point food, int score, boolean gameOver, boolean won,
                     int boardWidth, int boardHeight) {
        this.snake = snake;
        this.food = food;
        this.score = score;
        this.gameOver = gameOver;
        this.won = won;
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
    }

    public List<Point> getSnake() { return snake; }
    public void setSnake(List<Point> snake) { this.snake = snake; }
    public Point getFood() { return food; }
    public void setFood(Point food) { this.food = food; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public boolean isGameOver() { return gameOver; }
    public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }
    public boolean isWon() { return won; }
    public void setWon(boolean won) { this.won = won; }
    public int getBoardWidth() { return boardWidth; }
    public void setBoardWidth(int boardWidth) { this.boardWidth = boardWidth; }
    public int getBoardHeight() { return boardHeight; }
    public void setBoardHeight(int boardHeight) { this.boardHeight = boardHeight; }
}
