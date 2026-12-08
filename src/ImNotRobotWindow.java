import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class ImNotRobotWindow extends JFrame implements ActionListener {
    JLabel label1 = new JLabel("Сначала докажите что вы не робот!!!" + "\n");
    JLabel label2 = new JLabel("Что вы видите на картинке?");
    JLabel label = new JLabel("ПОЗДРАВЛЯЕМ ВЫ РОБОТ!!!!");
    JLabel labelPic = new JLabel("");
    JButton okBtn = new JButton("Ok");
    JTextField jTextField1 = new JTextField(10);

    GameWindow window=new GameWindow();

    int count = 0;

    public ImNotRobotWindow() throws HeadlessException, SQLException {
        setLayout(new FlowLayout());
        label1.setForeground(Color.red);
        label1.setFont(new Font("Arial", Font.PLAIN, 20));
        label2.setFont(new Font("Arial", Font.PLAIN, 20));
        add(label1);
        add(label2);
        add(label);
        label.setVisible(false);
        add(labelPic);
        add(jTextField1);
        add(okBtn);
        okBtn.addActionListener(this);
        window.setEnabled(false);

        ImageIcon icon1 = new ImageIcon("images/robot.png");
        Image image1 = icon1.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        labelPic.setIcon(new ImageIcon(image1));

        if (count == 3) {
            setVisible(false);
        }
        setSize(500, 450);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == okBtn) {
            if (count == 0) {

                if (jTextField1.getText().equals("iMKiZ")) {
                    count++;
                    ImageIcon icon2 = new ImageIcon("images/robott.jpg");
                    Image image2 = icon2.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
                    labelPic.setIcon(new ImageIcon(image2));
                    jTextField1.setText("");
                } else {
                    label2.setVisible(false);
                    label1.setText("Попробуйте еще раз.");
                }
            } else if (count == 1) {
                 label2.setText("Что вы видите на картинке?");
                if (jTextField1.getText().equals("qGphJD")) {
                    count++;
                    label1.setForeground(new Color(0xCC1156));
                    label1.setText("У вас есть всего 1 попытка :)");
                    ImageIcon icon3 = new ImageIcon("images/robot4original.jpg");
                    Image image3 = icon3.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
                    labelPic.setIcon(new ImageIcon(image3));
                    jTextField1.setText("");


                } else {
                    label1.setText("Может вы и правда робот?");
                }
            } else if (count == 2) {
                label2.setText("Что вы видите на картинке?");
                if (jTextField1.getText().equals("cralsist")) {
                    count++;
                    window.setEnabled(true);
                    setVisible(false);
                } else {
                    okBtn.setEnabled(false);
                    label2.setText("");
                    jTextField1.setText("");
                    label1.setText("Вы не прошли проверку :(");
                    label.setVisible(true);
                    label.setFont(new Font("Arial",Font.PLAIN,25));
                    label.setForeground(Color.RED);
                    ImageIcon icon5 = new ImageIcon("images/rb.jpg");
                    Image image5 = icon5.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
                    labelPic.setIcon(new ImageIcon(image5));
                }
            }


        }

    }


    public static void main(String[] args) throws SQLException {
        ImNotRobotWindow window = new ImNotRobotWindow();
        window.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}


