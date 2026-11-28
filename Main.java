import java.awt.*;
import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        Turtle ronaldo = new Turtle();
        ronaldo.width(3);

        //วาดฐานกระทง
        ronaldo.penColor(Color.GREEN);
        ronaldo.up();
        ronaldo.backward(100);
        ronaldo.down();

        for (int i = 0; i < 2; i++) {
            ronaldo.forward(200);
            ronaldo.right(90);
            ronaldo.forward(50);
            ronaldo.right(90);
        }
        //วาดกลีบกระทง
        ronaldo.penColor(Color.GREEN);
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 3; j++) {
                ronaldo.forward(40);
                ronaldo.left(120);
            }
            ronaldo.forward(40);
        }

        //วาดดอกไม้ตรงกลาง
        ronaldo.up();
        ronaldo.backward(100); // กลับมาตรงกลางขอบบน
        ronaldo.right(90);
        ronaldo.forward(15);   // เลื่อนลงมากลางฐานสี่เหลี่ยม
        ronaldo.left(90);
        ronaldo.down();

        ronaldo.penColor(Color.PINK);
        for (int i = 0; i < 36; i++) {
            ronaldo.forward(2);
            ronaldo.right(10);
        }
        //วาดเทียน
        ronaldo.up();
        ronaldo.left(90);
        ronaldo.forward(15);
        ronaldo.down();

        ronaldo.penColor(Color.ORANGE);
        ronaldo.width(6);
        ronaldo.forward(70);

        ronaldo.penColor(Color.RED);
        ronaldo.width(2);
        ronaldo.up();
        ronaldo.forward(5);
        ronaldo.right(90);
        ronaldo.down();
        for (int i = 0; i < 36; i++) {
            ronaldo.forward(1);
            ronaldo.left(10);
        }
        ronaldo.up();
        ronaldo.forward(100);
    }
}
