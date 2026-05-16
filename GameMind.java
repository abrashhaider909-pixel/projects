import javax.swing.*;
import java.awt.*;
import java.time.*;

public class GameMInd {
    public static void main(String[] args) {
        Main m=new Main();

    }

}
class Main extends JFrame{
    JLabel l1;
    JButton b1;
    JProgressBar p;
Main() {
    JPanel bgPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Image img = new ImageIcon("b2.jpeg").getImage();
            g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
        }
    };
    bgPanel.setLayout(new FlowLayout());
    setContentPane(bgPanel);

    // 3. Initialize components
    l1 = new JLabel("<html><center><font color='red'>Welcome</font></center><br> <center>To the best Mind Guessing Game</center></html>");
    l1.setFont(new Font("ADLaM Display", Font.BOLD, 67));

    ImageIcon logo = new ImageIcon("dd.jpeg");
    setIconImage(logo.getImage());

    JLabel l5 = new JLabel("                                            ");

    b1 = new JButton("START");
    p = new JProgressBar(0, 100);
    p.setStringPainted(true);

    b1.addActionListener(e -> {
        loading();
    });
    bgPanel.add(l1);
    bgPanel.add(l5);
    bgPanel.add(b1);
    bgPanel.add(p);

    setSize(1920, 1200);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
    void loading()
    {
        new Thread(()->{
            for (int i = 0; i <100 ; i++) {
                p.setValue(i);
                try {
                    Thread.sleep(30);
                } catch (Exception e) {
                }
            }
            new second();
            dispose();

        }).start();
    }
class second extends JFrame{
    JPanel bgPanel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Image img = new ImageIcon("iii.jpeg").getImage();
            g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
        }
    };

    JLabel l1;
        JButton b1,b2,b3,b4,b5;

        public second() {
            JButton b1, b2, b3, b4, b5,c1;

            setContentPane(bgPanel);
            bgPanel.setLayout(new BorderLayout());
            JPanel topPanel = new JPanel();

            b1 = new JButton("Column 1");
            b2 = new JButton("Column 2");
            b3 = new JButton("Column 3");
            b4 = new JButton("Column 4");
            b5 = new JButton("Column 5");
            topPanel.add(b1);
            topPanel.add(b2);
            topPanel.add(b3);
            topPanel.add(b4);
            topPanel.add(b5);
            topPanel.setBackground(Color.green);


            JPanel middlePanel = new JPanel();
            JTextArea text = new JTextArea("A                            B                           C                          D                          E\nF                            G                           H                          I                            J\nK                            L                           M                          N                          O\nP                            Q                           R                          S                          T\nU                            V                           W                          X                          Y\nZ");
            text.setEditable(false);
            middlePanel.setPreferredSize(new Dimension(800, 400));
            middlePanel.add(text);


JLabel l5,ll;

            JButton a1, a2, a3, a4, a5, a6;
            JPanel bottomPanel = new JPanel();
            bottomPanel.setPreferredSize(new Dimension(800, 400));


            a1 = new JButton("Column 1");
            a2 = new JButton("Column 2");
            a3 = new JButton("Column 3");
            a4 = new JButton("Column 4");
            a5 = new JButton("Column 5");
            a6=  new JButton("Column 6");
            c1=  new JButton("RESULT");
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(a1);
            buttonPanel.add(a2);
            buttonPanel.add(a3);
            buttonPanel.add(a4);
            buttonPanel.add(a5);
            buttonPanel.add(a6);

            ll=new JLabel("TUM Wha Souch Rha Ho");


            final String[] k = {""};
            final String[] k1 = {""};
            final String[] k2 = {""};
            final String[] k3 = {""};
            final String[] k4 = {""};
            final String[] k5 = {""};
            JTextArea output = new JTextArea(3, 50);
            output.setEditable(false);

    b1.addActionListener(e -> {
        k[0] +="A";
        k1[0]+="F";
        k2[0]+="K";
        k3[0]+="P";
        k4[0]+="U";
        k5[0]+="Z";


        output.append("A                            F                           K                          P                          U                          Z\n");
    });


            b2.addActionListener(e -> {
                k[0] +="B";
                k1[0]+="G";
                k2[0]+="L";
                k3[0]+="Q";
                k4[0]+="V";


                output.append("B                            G                           L                          Q                          V\n");
            });

            b3.addActionListener(e -> {
                k[0] +="C";
                k1[0]+="H";
                k2[0]+="M";
                k3[0]+="R";
                k4[0]+="W";
                output.append("C                            H                           M                          R                          W\n");
            });

            b4.addActionListener(e -> {
                k[0] +="D";
                k1[0]+="I";
                k2[0]+="N";
                k3[0]+="S";
                k4[0]+="X";
                output.append("D                            I                           N                          S                          X\n");
            });

            b5.addActionListener(e -> {
                k[0] +="E";
                k1[0]+="J";
                k2[0]+="O";
                k3[0]+="T";
                k4[0]+="Y";
                output.append("E                            J                           O                          T                          Y\n");
            });
            final int[] i = {0};
            final String result[]={""};
            a1.addActionListener(e->{
                if (i[0] < k[0].length()) {
                    result[0] += k[0].charAt(i[0]); // Pick the i-th letter from the string
                    i[0]++;


            }});
            a2.addActionListener(e->{
                if (i[0] < k1[0].length()) {
                    result[0] += k1[0].charAt(i[0]); // Pick the i-th letter from the string
                    i[0]++;


                }
            });
            a3.addActionListener(e->{
                if (i[0] < k2[0].length()) {
                    result[0] += k2[0].charAt(i[0]); // Pick the i-th letter from the string
                    i[0]++;


                }
            });
            a4.addActionListener(e->{
                if (i[0] < k3[0].length()) {
                    result[0] += k3[0].charAt(i[0]); // Pick the i-th letter from the string
                    i[0]++;


                }
            });
            a5.addActionListener(e->{
                if (i[0] < k4[0].length()) {
                    result[0] += k4[0].charAt(i[0]); // Pick the i-th letter from the string
                    i[0]++;


                }
            });
            a6.addActionListener(e->{
                if (i[0] < k5[0].length()) {
                    result[0] += k5[0].charAt(i[0]); // Pick the i-th letter from the string
                    i[0]++;


                }

            });


c1.addActionListener(e->{
    ll.setText(result[0]);
});

l5=new JLabel("                                                                                                                                                                                                                                                                                                                                                            ");
            // 🔹 Add to Frame



            topPanel.setOpaque(false);
            middlePanel.setOpaque(false);
            bottomPanel.setOpaque(false);
            buttonPanel.setOpaque(false);
            text.setOpaque(false);
            output.setOpaque(false);


            bottomPanel.add(buttonPanel);

            setLayout(new FlowLayout());
            bgPanel.add(topPanel, BorderLayout.NORTH);
            bgPanel.add(middlePanel,BorderLayout.CENTER);
            bgPanel.  add(buttonPanel, BorderLayout.SOUTH);
            bottomPanel.add(l5, BorderLayout.SOUTH);
            buttonPanel.add(output, BorderLayout.SOUTH);
            add(bottomPanel, BorderLayout.SOUTH);
            bottomPanel.add(output);
            bottomPanel.setBackground(Color.GREEN);
           bottomPanel.add(l5, BorderLayout.SOUTH);
            bottomPanel.add(c1);

            bottomPanel.add(ll);

                setSize(1920, 1200);
                setVisible(true);
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            }}


    }
