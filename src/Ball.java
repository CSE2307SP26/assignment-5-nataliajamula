
class Ball {
    private double x;
    private double y;
    private double xVelocity;
    private double yVelocity;
    private final double radius;

    public Ball(double x, double y, double xVelocity, double yVelocity, double radius) {
        this.x = x;
        this.y = y;
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;
        this.radius = radius;
    }

    public void move() {
        x += xVelocity;
        y += yVelocity;
    }

    public void bounceOffWalls() {
        if (x + radius > 1 || x - radius < 0) {
            xVelocity = -xVelocity;
        }
        if (y + radius > 1 || y - radius < 0) {
            yVelocity = -yVelocity;
        }
    }

    public boolean isCollidingWith(Ball other) {
        return distanceTo(other.x, other.y) < 2 * radius;
    }

    public boolean isCollidingWith(Player player) {
        return distanceTo(player.getX(), player.getY()) < 2 * radius;
    }

    public void reverseVelocity() {
        xVelocity = -xVelocity;
        yVelocity = -yVelocity;
    }

    public void draw() {
        StdDraw.filledCircle(x, y, radius);
    }

    private double distanceTo(double otherX, double otherY) {
        double xDifference = x - otherX;
        double yDifference = y - otherY;
        return Math.sqrt(xDifference * xDifference + yDifference * yDifference);
    }
}