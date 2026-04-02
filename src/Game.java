import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

    private static final double MIN_BALL_SPEED = 0.005;
    private static final double MAX_BALL_SPEED = 0.01;
    private static final int STARTING_BALL_COUNT = 3;
    private static final double CIRCLE_RADIUS = 0.025;
    private static final double PLAYER_SPEED = 0.01;
    private static final double PLAYER_START_X = 0.5;
    private static final double PLAYER_START_Y = 0.5;
    private static final long SCORE_INTERVAL_MS = 1000;
    private static final long BALL_SPAWN_INTERVAL_MS = 10000;
    private static final int FRAME_DELAY_MS = 10;

    private final List<Ball> balls;
    private final Player player;

    private int score;
    private int highScore;
    private long lastScoreTime;
    private long lastBallSpawnTime;

    public Game() {
        balls = new ArrayList<>();
        player = new Player(PLAYER_START_X, PLAYER_START_Y, CIRCLE_RADIUS, PLAYER_SPEED);
        resetGame();
    }

    public static void main(String[] args) {
        StdDraw.enableDoubleBuffering();
        Game game = new Game();
        game.run();
    }

    public void run() {
        while (true) {
            updateGame();
            drawGame();
            StdDraw.pause(FRAME_DELAY_MS);
        }
    }

    private void updateGame() {
        moveBalls();
        handleBallCollisions();
        handlePlayerMovement();
        updateScore();
        spawnBallWhenNeeded();

        if (playerWasHit()) {
            resetGame();
        }
    }

    private void drawGame() {
        StdDraw.clear();

        StdDraw.setPenColor(Color.RED);
        for (Ball ball : balls) {
            ball.draw();
        }

        StdDraw.setPenColor(Color.BLACK);
        player.draw();

        StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
        StdDraw.show();
    }

    private void moveBalls() {
        for (Ball ball : balls) {
            ball.move();
            ball.bounceOffWalls();
        }
    }

    private void handleBallCollisions() {
        for (int i = 0; i < balls.size(); i++) {
            for (int j = i + 1; j < balls.size(); j++) {
                if (balls.get(i).isCollidingWith(balls.get(j))) {
                    balls.get(i).reverseVelocity();
                    balls.get(j).reverseVelocity();
                }
            }
        }
    }
    private void handlePlayerMovement() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
            player.moveUp();
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
            player.moveDown();
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
            player.moveLeft();
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
            player.moveRight();
        }

        player.keepInsideBounds();
    }

    private boolean playerWasHit() {
        for (Ball ball : balls) {
            if (ball.isCollidingWith(player)) {
                return true;
            }
        }
        return false;
    }

    private void updateScore() {
        long now = System.currentTimeMillis();
        if (now > lastScoreTime + SCORE_INTERVAL_MS) {
            score++;
            if (score > highScore) {
                highScore = score;
            }
            lastScoreTime = now;
        }
    }

    private void spawnBallWhenNeeded() {
        long now = System.currentTimeMillis();
        if (now > lastBallSpawnTime + BALL_SPAWN_INTERVAL_MS) {
            balls.add(createRandomBall());
            lastBallSpawnTime = now;
        }
    }

    private void resetGame() {
        balls.clear();
        for (int i = 0; i < STARTING_BALL_COUNT; i++) {
            balls.add(createRandomBall());
        }

        score = 0;
        player.resetPosition(PLAYER_START_X, PLAYER_START_Y);
        lastScoreTime = System.currentTimeMillis();
        lastBallSpawnTime = System.currentTimeMillis();
    }

    private Ball createRandomBall() {
        double x = Math.random();
        double y = Math.random();
        double xVelocity = randomSpeed();
        double yVelocity = randomSpeed();
        return new Ball(x, y, xVelocity, yVelocity, CIRCLE_RADIUS);
    }

    private double randomSpeed() {
        return Math.random() * (MAX_BALL_SPEED-MIN_BALL_SPEED) + MIN_BALL_SPEED;
    }
}




