package com.es.gs.service;

import com.es.gs.model.Direction;
import com.es.gs.model.GameState;
import com.es.gs.model.Point;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SnakeGameService {

    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;

    private final LinkedList<Point> snake = new LinkedList<>();
    private Point food;
    private Direction currentDirection;
    private Direction pendingDirection;
    private int score;
    private boolean gameOver;
    private boolean won;

    public GameState newGame() {
        snake.clear();
        int startX = WIDTH / 2;
        int startY = HEIGHT / 2;
        snake.add(new Point(startX, startY));
        snake.add(new Point(startX - 1, startY));
        snake.add(new Point(startX - 2, startY));

        currentDirection = Direction.RIGHT;
        pendingDirection = Direction.RIGHT;
        score = 0;
        gameOver = false;
        won = false;
        spawnFood();

        return getState();
    }

    public GameState tick(Direction newDirection) {
        if (gameOver) return getState();

        if (newDirection != null && !isOpposite(newDirection, currentDirection)) {
            pendingDirection = newDirection;
        }
        currentDirection = pendingDirection;

        Point head = snake.getFirst();
        Point newHead = move(head, currentDirection);

        if (isOutOfBounds(newHead)) {
            gameOver = true;
            return getState();
        }

        boolean eating = newHead.equals(food);

        if (collidesWithSelf(newHead, eating)) {
            gameOver = true;
            return getState();
        }

        snake.addFirst(newHead);

        if (eating) {
            score++;
            won = snake.size() == WIDTH * HEIGHT;
            if (!won) {
                spawnFood();
            }
        } else {
            snake.removeLast();
        }

        return getState();
    }

    private boolean isOpposite(Direction a, Direction b) {
        return switch (a) {
            case UP -> b == Direction.DOWN;
            case DOWN -> b == Direction.UP;
            case LEFT -> b == Direction.RIGHT;
            case RIGHT -> b == Direction.LEFT;
        };
    }

    private Point move(Point p, Direction d) {
        return switch (d) {
            case UP -> new Point(p.getX(), p.getY() - 1);
            case DOWN -> new Point(p.getX(), p.getY() + 1);
            case LEFT -> new Point(p.getX() - 1, p.getY());
            case RIGHT -> new Point(p.getX() + 1, p.getY());
        };
    }

    private boolean isOutOfBounds(Point p) {
        return p.getX() < 0 || p.getX() >= WIDTH || p.getY() < 0 || p.getY() >= HEIGHT;
    }

    private boolean collidesWithSelf(Point newHead, boolean eating) {
        if (eating) {
            return snake.contains(newHead);
        }
        for (int i = 0; i < snake.size() - 1; i++) {
            if (newHead.equals(snake.get(i))) {
                return true;
            }
        }
        return false;
    }

    private void spawnFood() {
        Random rand = new Random();
        List<Point> available = new ArrayList<>();
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                Point p = new Point(x, y);
                if (!snake.contains(p)) {
                    available.add(p);
                }
            }
        }
        food = available.get(rand.nextInt(available.size()));
    }

    private GameState getState() {
        return new GameState(
                new ArrayList<>(snake),
                food, score, gameOver, won, WIDTH, HEIGHT
        );
    }
}
