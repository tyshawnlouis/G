public class Main {
    public static void main(String[] args) {

        Ball[] balls = new Ball[3]; // ARRAY OF OBJECTS

        balls[0] = new Ball(0, 0);
        balls[1] = new Ball(10, 5);
        balls[2] = new Ball(20, 10);

        Hole hole = new Hole(50, 50, balls[0]);

        // LOOP THROUGH ARRAY OF OBJECTS
        for (int i = 0; i < balls.length; i++) {
            balls[i].display();        // no parameters
            balls[i].move(5, 3);       // with parameters
            balls[i].slowDown();       // no parameters
        }

        hole.checkWin();
    }
}