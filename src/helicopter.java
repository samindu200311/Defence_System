import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class helicopter  extends JFrame implements Wepones  {
    private JPanel toppanel;
    private JPanel toppanel12;
    private JPanel toppanel13;
    private JPanel toppanel11;
    private JLabel postitonlabel;
    private JButton shoot;
    private JButton MissileOperation;
    private JButton RedarOperation;
    private JButton RotateShooting;
    private JScrollPane scrollPane;
    private JTextArea textArea;
    private JTextField textField;
    private JButton sendButton;
    private JPanel southpanel;
    private Controller controller;
    private JPanel panel;


    helicopter(Controller controller){
        this.controller=controller;
        setTitle("Helicopter");
        setSize(900,400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setBackground(Color.BLACK);
        setLayout(new GridLayout(1,2));
        panel=new JPanel(new BorderLayout());
        panel.setBackground(Color.black);
        setResizable(false);
        toppanel=new JPanel(new GridLayout(3,1));
        toppanel.setBackground(Color.black);
        //toppanel11=new JPanel(new GridLayout(2,2));
        ImageIcon imageIcon=new ImageIcon("D:/ICET/OOP_Final/OOP_Final/src/343884-COD-Call-of-Duty-Black-Ops-Cold-War-Video-Game-Call-of-Duty-Helicopter.jpg");
        Image img=imageIcon.getImage();
        Image temp=img.getScaledInstance(500,400,Image.SCALE_SMOOTH);
        ImageIcon  resiize=new ImageIcon(temp);
        JLabel imagelabel=new JLabel(resiize);


        postitonlabel=new JLabel("Area Not Cleared");
        postitonlabel.setBackground(Color.black);
        postitonlabel.setForeground(Color.red);
        postitonlabel.setOpaque(true);

        shoot=new JButton("Shoot");
        shoot.setBackground(Color.gray);
        shoot.setForeground(Color.red);
        shoot.setOpaque(true);
        shoot.setBorderPainted(false);
        MissileOperation=new JButton("Missile Operation");
        MissileOperation.setBackground(Color.darkGray);
        MissileOperation.setForeground(Color.red);
        MissileOperation.setOpaque(true);
       MissileOperation.setBorderPainted(false);

        RedarOperation=new JButton("Redar Operation");
        RedarOperation.setBackground(Color.darkGray);
        RedarOperation.setForeground(Color.red);
        RedarOperation.setOpaque(true);
        RedarOperation.setBorderPainted(false);
        RotateShooting=new JButton("Rotate Shooting");
        RotateShooting.setBackground(Color.GRAY);
        RotateShooting.setForeground(Color.red);
        RotateShooting.setOpaque(true);
        RotateShooting.setBorderPainted(false);
        shoot.setEnabled(false);
        MissileOperation.setEnabled(false);
        RedarOperation.setEnabled(false);
        RotateShooting.setEnabled(false);


        toppanel11=new JPanel(new FlowLayout(FlowLayout.LEFT));
        toppanel11.setBackground(Color.black);
        toppanel11.add(postitonlabel);
        toppanel12=new JPanel(new GridLayout(1,2));
        toppanel12.add(shoot);
        toppanel12.setBackground(Color.black);
        toppanel12.add(MissileOperation);
        toppanel13=new JPanel(new GridLayout(1,2));
        toppanel13.add(RedarOperation);
        toppanel13.add(RotateShooting);


        toppanel.add(toppanel11);
        toppanel.add(toppanel12);
        toppanel.add(toppanel13);



        textArea=new JTextArea(15,40);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        scrollPane=new JScrollPane(textArea);
        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI(){
            @Override
            public void configureScrollBarColors(){
                this.trackColor=Color.black;
                this.thumbColor=Color.red;
            }
        });
        textArea.setBackground(Color.black);
        textArea.setForeground(Color.red);


        textField=new JTextField(30);
        textField.setBackground(Color.black);
        textField.setForeground(Color.red);
        sendButton=new JButton("Send");
        sendButton.setBackground(Color.red);
        sendButton.setForeground(Color.white);
        sendButton.setOpaque(true);
        sendButton.setBorderPainted(false);
        textField.setFocusable(true);
        sendButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent event){
                String name = getTitle();
                String message = textField.getText();
                controller.sendMessage(name,message);
                textField.setText("");



            }
        });
        southpanel=new JPanel(new FlowLayout());
        southpanel.setBackground(Color.darkGray);
        southpanel.add(textField);
        southpanel.add(sendButton);
        panel.add("North",toppanel);
        panel.add("Center",scrollPane);
        panel.add("South",southpanel);
        add(panel);
        add(imagelabel);

        pack();
        setVisible(true);












    }
    @Override
    public void setMessage(String name,String message){
        textArea.append(name+":"+message+"\n");

    }
    @Override
    public String getName(){
        return getTitle();
    }
    @Override
    public void enableButtons(int num){
        if(num>80){
            shoot.setEnabled(true);
            MissileOperation.setEnabled(true);
            RedarOperation.setEnabled(true);
            RotateShooting.setEnabled(true);
        } else if (num>60) {
            shoot.setEnabled(true);
            MissileOperation.setEnabled(true);
            RedarOperation.setEnabled(true);
        } else if (num>40) {
            shoot.setEnabled(true);
            MissileOperation.setEnabled(true);
        } else if (num>30) {
            shoot.setEnabled(true);
        }else {
            shoot.setEnabled(false);
            MissileOperation.setEnabled(false);
            RedarOperation.setEnabled(false);
            RotateShooting.setEnabled(false);
        }

    }
    public void updateLabel(boolean check){
        if(check) {
            postitonlabel.setText("Area Cleared");
        }else{
            postitonlabel.setText("Area Not Cleared");
        }
    }

}
