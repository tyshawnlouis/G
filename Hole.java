public class Hole {

    private int x;
    private int y;

    // OBJECT AS INSTANCE VARIABLE (REQUIRED)
    private Ball targetBall;

    public Hole(int x, int y, Ball targetBall) {
        this.x = x;
        this.y = y;
        this.targetBall = targetBall;
    }

    public void checkWin() {
        if (targetBall.getX() == x && targetBall.getY() == y) {
            System.out.println("You made the shot!");
        } else {
            System.out.println("Keep trying!");
        }
    }
}