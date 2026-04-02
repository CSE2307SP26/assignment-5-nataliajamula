

class Player {
    private double x;
    private double y;
    private final double radius;
    private final double speed;

    public Player(double x, double y, double radius, double speed) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.speed = speed;
    }
    public void moveUp() {
        y += speed;
    }
    public void moveDown() {
        y -= speed;
    }
    public void moveLeft() {
        x -= speed;
    }
    public void moveRight() {
        x += speed;
    }
    public void keepInsideBounds() {
        if (x > 1) {
            x = 1;
        }
        if (x < 0) {
            x = 0;
        }
        if (y > 1) {
            y = 1;
        }
        if (y < 0) {
            y = 0;
        }
    }

    public void draw() {
        StdDraw.filledCircle(x, y, radius);
    }

    public void resetPosition(double startX, double startY) {
        x = startX;
        y = startY;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}