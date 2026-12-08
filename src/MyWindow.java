import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class MyWindow extends JFrame implements ActionListener {
    JTextField loginField = new JTextField("login", 10);
    JTextField passwordField = new JTextField("password", 10);
    JButton playBtn = new JButton("Play");
    JLabel label = new JLabel("");
    Players1DAO players1DAO = new Players1DAO();


    public MyWindow() throws SQLException {
        setLayout(new FlowLayout());
        add(loginField);
        add(passwordField);
        add(label);
        add(playBtn);
        playBtn.addActionListener(this);
        setSize(3500, 1000);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String login = loginField.getText();
        String password = passwordField.getText();

        if (e.getSource() == playBtn) {
            try {
                if (players1DAO.play(new Players1(login, password))) {
                    label.setText("");
                    ImNotRobotWindow robotWindow = new ImNotRobotWindow();
                    robotWindow.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
                    setVisible(false);

                } else {
                    label.setForeground(Color.red);
                    label.setText("SXAL UNES");
                }
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}

