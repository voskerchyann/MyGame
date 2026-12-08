import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NewGame extends JFrame implements MouseListener {
    JButton button = new JButton("click here");
    JLabel label = new JLabel("");
    JButton button1 = new JButton("HELP");


    int count = 0;

    public NewGame() throws HeadlessException {
        setLayout(new FlowLayout());
        button.setBounds(40, 50, 100, 50);
        button1.setBounds(40, 50,100,50);
        add(button);
        add(label);
        button1.addMouseListener(this);
        add(button1);
        button1.setVisible(false);

        button.addMouseListener(this);
        setSize(700, 700);
        setVisible(true);
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource()==button1){
        label.setText("WOW YOU WIN!!!");
        label.setForeground(Color.red);
        label.setSize(15,15);
        button.setVisible(false);
        button1.setVisible(false);

        }

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        count++;
        int x = (int) (Math.random() * 500);
        int y = (int) (Math.random() * 500);
        button.setLocation(x, y);
        if (count == 5) {
            button1.setVisible(true);
            button1.setLocation(20,60);
        }

    }


    @Override
    public void mouseExited(MouseEvent e) {

    }

    public static void main(String[] args) {
        NewGame game = new NewGame();
    }
}
