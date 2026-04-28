public class Ball {
    private int x;
    private int y;

    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void display() {
        System.out.println("Ball position: (" + x + ", " + y + ")");
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void slowDown() {
        System.out.println("Ball is slowing down...");
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}