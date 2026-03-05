import javax.swing.*;
import javax.swing.JFrame;

public class BookRegistryApp {
    public static void main(String[] args) {
JFrame frame = new JFrame("Book Registry System");
frame.setSize(400,350);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

BookRegistryPanel panel  = new BookRegistryPanel();

frame.add(panel);

frame.setVisible(true);

    }
}