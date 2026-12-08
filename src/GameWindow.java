import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

public class GameWindow extends JFrame implements ActionListener {
    JLabel label = new JLabel("");
    JLabel mineLabel=new JLabel("");
    JLabel labelSteave = new JLabel("");
    JLabel labelAlex = new JLabel("");
    JButton playBtn = new JButton("Play");
    JButton change = new JButton("изменить скин");
    JButton selectBtn = new JButton("выбрать");
    ImageIcon iconAlex = new ImageIcon("images/alex.png");
    ImageIcon iconSteave = new ImageIcon("images/steave.png");
    ImageIcon iconPole = new ImageIcon("images/pole2.png");
    ImageIcon iconReka = new ImageIcon("images/reka.jpg");
    ImageIcon iconDomik = new ImageIcon("images/domiik.jpg");
    ImageIcon iconZombie = new ImageIcon("images/zombi2.png");
    ImageIcon iconDied = new ImageIcon("images/died.PNG");

    JButton start = new JButton("Start");
    JButton right = new JButton("Вправо");
    JButton left = new JButton("Влево");

    JButton DoorBtn = new JButton("Входить");
    JButton dontOpen = new JButton("Не входить");
    JButton hitBtn = new JButton("бить!");
    JButton yesBtn = new JButton("Да");
    JButton noBtn = new JButton("Нет");
    JButton eatBtn = new JButton("Кушать");

    JLabel pLabel = new JLabel();

    int hits = 0;


    JComboBox<String> comboBox;

    Players1DAO players1DAO = new Players1DAO();

    public GameWindow() throws HeadlessException, SQLException {
        setLayout(new FlowLayout());
        add(label);
        add(mineLabel);
        add(labelSteave);
        add(labelAlex);
        add(playBtn);
        add(selectBtn);
        add(start);
        add(change);
        add(pLabel);
        add(DoorBtn);
        add(dontOpen);
        add(left);
        add(right);
        add(hitBtn);
        add(yesBtn);
        add(noBtn);
        add(eatBtn);

        ImageIcon iconMine=new ImageIcon("images/mine.jpg");
        Image mineImg=iconMine.getImage().getScaledInstance(700,500,Image.SCALE_SMOOTH);
        mineLabel.setIcon(new ImageIcon(mineImg));


        String[] skins = {"Steave", "Alex"};
        comboBox = new JComboBox<>(skins);
        add(comboBox);

        playBtn.addActionListener(this);
        selectBtn.addActionListener(this);
        comboBox.addActionListener(this);
        start.addActionListener(this);
        change.addActionListener(this);
        yesBtn.addActionListener(this);
        noBtn.addActionListener(this);
        eatBtn.addActionListener(this);

        selectBtn.setVisible(false);
        comboBox.setVisible(false);
        start.setVisible(false);
        change.setVisible(false);
        yesBtn.setVisible(false);
        noBtn.setVisible(false);
        eatBtn.setVisible(false);

        left.addActionListener(this);
        right.addActionListener(this);
        DoorBtn.addActionListener(this);
        dontOpen.addActionListener(this);
        hitBtn.addActionListener(this);

        right.setVisible(false);
        left.setVisible(false);
        DoorBtn.setVisible(false);
        dontOpen.setVisible(false);
        hitBtn.setVisible(false);


        setSize(3500, 1000);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == playBtn) {
            mineLabel.setVisible(false);
            playBtn.setVisible(false);
            change.setVisible(true);
            selectBtn.setVisible(true);
            label.setText("Пожалуйста выберите персонажа:");
            label.setFont(new Font("Arial", Font.PLAIN, 30));

            ImageIcon iconSteave = new ImageIcon("images/steave.png");
            Image image1 = iconSteave.getImage().getScaledInstance(200, 400, Image.SCALE_SMOOTH);
            labelSteave.setIcon(new ImageIcon(image1));

            labelAlex.setIcon(null);
        }

        if (e.getSource() == change) {
            comboBox.setVisible(true);
            change.setVisible(false);
        }

        if (e.getSource() == comboBox) {
            if (comboBox.getSelectedIndex() == 0) {
                Image image1 = iconSteave.getImage().getScaledInstance(200, 400, Image.SCALE_SMOOTH);
                labelSteave.setIcon(new ImageIcon(image1));
                labelAlex.setIcon(null);
            } else if (comboBox.getSelectedIndex() == 1) {
                Image image2 = iconAlex.getImage().getScaledInstance(200, 400, Image.SCALE_SMOOTH);
                labelSteave.setIcon(null);
                labelAlex.setIcon(new ImageIcon(image2));
            }
        }


        if (e.getSource() == selectBtn) {
            change.setVisible(false);
            selectBtn.setVisible(false);
            comboBox.setVisible(false);
            start.setVisible(true);
            if (comboBox.getSelectedIndex() == 0) {
                Image image = iconSteave.getImage().getScaledInstance(50, 100, Image.SCALE_SMOOTH);
                labelSteave.setIcon(new ImageIcon(image));
                labelSteave.setVisible(true);
                labelAlex.setVisible(false);
            } else {
                labelAlex.setSize(50, 100);
                Image image = iconAlex.getImage().getScaledInstance(50, 100, Image.SCALE_SMOOTH);
                labelAlex.setIcon(new ImageIcon(image));
                labelAlex.setVisible(true);
                labelSteave.setVisible(false);
            }
            label.setText("");
        }

        if (e.getSource() == start) {
            start.setEnabled(false);
            start.setText("<-- это вы ");


            Image poleImage = iconPole.getImage().getScaledInstance(800, 700, Image.SCALE_SMOOTH);
            left.setVisible(true);
            right.setVisible(true);
            pLabel.setIcon(new ImageIcon(poleImage));
            label.setVisible(true);
            label.setText("Вы идете по полю, и у вас 2 пути, куда свернуть?");

        }

        if (e.getSource() == right) {
            left.setVisible(false);
            right.setVisible(false);
            Image domikImg = iconDomik.getImage().getScaledInstance(700, 600, Image.SCALE_SMOOTH);
            pLabel.setIcon(new ImageIcon(domikImg));
            label.setText("Вы подошли к домику, хотите ли войти?");
            DoorBtn.setVisible(true);
            dontOpen.setVisible(true);
        }

        if (e.getSource() == DoorBtn) {
            label.setText("О нет, это ЗОМБИ!");
            hitBtn.setVisible(true);
            Image zombieImg = iconZombie.getImage().getScaledInstance(550, 600, Image.SCALE_SMOOTH);
            pLabel.setIcon(new ImageIcon(zombieImg));
            DoorBtn.setVisible(false);
            dontOpen.setVisible(false);

        }
        if (e.getSource() == hitBtn) {
            hits++;
            if (hits == 5) {
                label.setForeground(Color.RED);
                label.setText("Черт! Он сильнее! надо покушать и набраться сил.");
                hitBtn.setEnabled(false);
                eatBtn.setVisible(true);
            }

            if(hits==10){
                label.setForeground(Color.red);
                label.setText("ДАВАЙ БЫСТРЕЕ Я БОЮСЬ !!!");
            }

            if (hits == 20) {
                label.setVisible(false);
                labelSteave.setVisible(false);
                labelAlex.setVisible(false);
                start.setVisible(false);
                ImageIcon iconWin = new ImageIcon("images/win.png");
                Image winImg = iconWin.getImage().getScaledInstance(700, 700, Image.SCALE_SMOOTH);
                pLabel.setIcon(new ImageIcon(winImg));
                hitBtn.setVisible(false);
            }

        }
        if (e.getSource() == eatBtn) {
            hitBtn.setEnabled(true);
            eatBtn.setVisible(false);
        } else if (e.getSource() == left) {
            Image rekaImg = iconReka.getImage().getScaledInstance(700, 700, Image.SCALE_SMOOTH);
            hitBtn.setVisible(false);
            eatBtn.setVisible(false);
            label.setText("Вода - источник жизни, хотите поплавать?");
            yesBtn.setVisible(true);
            noBtn.setVisible(true);
            pLabel.setIcon(new ImageIcon(rekaImg));
            right.setVisible(false);
            left.setVisible(false);
        }
        if (e.getSource() == yesBtn) {
            label.setForeground(Color.RED);
            label.setText("Увы...Оказалось вы не умели плавать...");
            Image diedImg = iconDied.getImage().getScaledInstance(700, 700, Image.SCALE_SMOOTH);
            pLabel.setIcon(new ImageIcon(diedImg));
            ImageIcon iconDagax=new ImageIcon("images/dagax.png");
            Image dagaxImg=iconDagax.getImage().getScaledInstance(100,150,Image.SCALE_SMOOTH);
            labelSteave.setIcon(new ImageIcon(dagaxImg));
            labelAlex.setIcon(new ImageIcon(dagaxImg));
            yesBtn.setVisible(false);
            noBtn.setVisible(false);
        } else if (e.getSource() == noBtn) {
            label.setForeground(Color.green);
            label.setText("Поздравляем! Вы нашли свою деревню!");
            noBtn.setVisible(false);
            yesBtn.setVisible(false);
            ImageIcon iconDerevnya = new ImageIcon("images/derev.png");
            Image derevnyaIMG = iconDerevnya.getImage().getScaledInstance(750, 700, Image.SCALE_SMOOTH);
            pLabel.setIcon(new ImageIcon(derevnyaIMG));
        }

        else if(e.getSource()==dontOpen){
            label.setForeground(Color.green);
            label.setText("Поздравляем! Вы нашли свою деревню и не попались зомби!");
            noBtn.setVisible(false);
            yesBtn.setVisible(false);
            DoorBtn.setVisible(false);
            dontOpen.setVisible(false);
            ImageIcon iconDerevnya = new ImageIcon("images/derev.png");
            Image derevnyaIMG = iconDerevnya.getImage().getScaledInstance(750, 700, Image.SCALE_SMOOTH);
            pLabel.setIcon(new ImageIcon(derevnyaIMG));
        }



    }

    public static void main(String[] args) throws SQLException {
        GameWindow window = new GameWindow();
        window.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
