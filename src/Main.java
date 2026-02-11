import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //declare the name in the ""
        JFrame frame = new JFrame("");
        UI panel = UI.getInstance();
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // press x on the screen to close program
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        //declare whole basic setting, ex: n * m cells in map
        //Create cells by entering how many normal, reward, and trap:
        //Calculate index by cell position (x, y): index = x * n + y
    }
}
