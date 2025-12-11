import javax.swing.*;
import java.awt.*;

class Main extends JFrame {
    public Main() {
        setTitle("Верхнє центральне вікно");
        setSize(200, 300);

        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - 200) / 2;
        int y = 0;
        setLocation(x, y);

        getContentPane().setBackground(Color.RED);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

public class MainLab {
    public static void main(String[] args) {

        Main w = new Main();
        w.setVisible(true);

        System.out.println("=== Друге вікно ===");
        System.out.println("Size: " + w.getSize());
        System.out.println("Location: " + w.getLocation());
        System.out.println("Title: " + w.getTitle());
        System.out.println("Visible: " + w.isVisible());
    }
}
