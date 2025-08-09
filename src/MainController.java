import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.basic.BasicMenuUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.concurrent.Flow;

public class MainController extends JFrame implements Wepones{
    private JPanel toppanel;
    private JPanel toppanel1_1;
    private JPanel toppanel1;
    private JPanel toppanel2;
    private JPanel CenterPanel;
    private JCheckBox checkBox1;
    private JCheckBox checkBox2;
    private JComboBox<String> dropdownMenu;
    private JButton collectInformations;
    private JTextArea textArea;
    private JScrollPane scrollPane;
    private JLabel PositonLable;

    private JSlider slider;
    private JButton button;
    private JTextField textField;
    private Controller controller;

    MainController(Controller controller){
        this.controller=controller;
        setSize(900,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Main Controller");
        setLayout(new GridLayout(1,2));
        ImageIcon background =new ImageIcon("D:/ICET/OOP_Final/OOP_Final/src/swingApp1.jpg");
        Image img=background.getImage();
        Image temp=img.getScaledInstance(500,400,Image.SCALE_SMOOTH);
        ImageIcon  resiize=new ImageIcon(temp);
        JLabel imagelabel=new JLabel(resiize);

        //toppanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
        toppanel=new JPanel(new BorderLayout());
        toppanel.setBackground(Color.BLACK);
        toppanel1_1=new JPanel(new BorderLayout());
        toppanel1_1.setBackground(Color.BLACK);
        toppanel1=new JPanel(new FlowLayout(FlowLayout.LEFT));
        toppanel1.setBackground(Color.BLACK);
        toppanel2=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        toppanel2.setBackground(Color.BLACK);

        textArea=new JTextArea(10,50);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(Color.BLACK);
        textArea.setForeground(Color.red);
        scrollPane=new JScrollPane(textArea);
        scrollPane.setBackground(Color.BLACK);
//        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
//            @Override
//            protected void configureScrollBarColors() {
//                this.thumbColor = Color.RED;
//            }
//        });
        scrollPane.getHorizontalScrollBar().setUI(new BasicScrollBarUI(){
            @Override
            public void configureScrollBarColors(){
                this.thumbColor=Color.red;
                this.trackColor=Color.BLACK;
            }
        });
        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI(){
            @Override
            public void configureScrollBarColors(){
                this.thumbColor=Color.red;
                this.trackColor=Color.BLACK;
            }
        });
        checkBox1=new JCheckBox("Area Clear");
        checkBox1.setForeground(Color.RED);
        checkBox1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean check=checkBox1.isSelected();
                controller.checkposition(check);
            }
        });
        String[] choices={"Helicopter","Submarine","Tank"};
        dropdownMenu=new JComboBox<>(choices);
        dropdownMenu.setForeground(Color.red);
        collectInformations=new JButton("Collect Informations");
        collectInformations.setBackground(Color.red);
        collectInformations.setOpaque(true);
        collectInformations.setBorderPainted(false);
        collectInformations.setForeground(Color.white);
        toppanel1.add(dropdownMenu);
        toppanel1.add(collectInformations);
        toppanel.add(toppanel1,BorderLayout.WEST);

        toppanel2.add(checkBox1);
        toppanel.add(toppanel2,BorderLayout.EAST);


        CenterPanel=new JPanel(new GridLayout(2,1));
        CenterPanel.setBackground(Color.BLACK);
        JPanel message=new JPanel(new BorderLayout());
        message.setBackground(Color.BLACK);
        PositonLable=new JLabel("Position");
        PositonLable.setFont(new Font("",1,40));
        PositonLable.setForeground(Color.RED);
        message.add(PositonLable, BorderLayout.WEST);
        button=new JButton("Send Mesaage");
        button.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent event){
                String name=getTitle();
                String message= textField.getText();
                controller.sendMessage(name,message);


            }
        });
        button.setBackground(Color.red);
        button.setForeground(Color.white);
        button.setOpaque(true);
        button.setBorderPainted(false);
        //button.setBounds(20,10,140,130);
        //message.add(button,BorderLayout.EAST);
        slider=new JSlider(0,100,10);
        slider.setPaintTicks(true);
        slider.setPaintTrack(true);
        slider.setPaintLabels(true);
        slider.setBackground(Color.DARK_GRAY);
        slider.setForeground(Color.red);
        slider.setOpaque(true);
        slider.setLabelTable(slider.createStandardLabels(20));
        slider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int value=slider.getValue();
                controller.updateAll(value);
            }
        });


        CenterPanel.add(message);
        CenterPanel.add(slider);
        JPanel southpanel=new JPanel(new BorderLayout());
        southpanel.setBackground(Color.darkGray);
        textField=new JTextField();
        textField.setBackground(Color.black);
        textField.setForeground(Color.red);
        southpanel.add(textField,BorderLayout.CENTER);
        southpanel.add(scrollPane,BorderLayout.NORTH);
        southpanel.add(button,BorderLayout.SOUTH);



        toppanel1_1.add("North",toppanel);
        toppanel1_1.add("Center",CenterPanel);
        toppanel1_1.add("South",southpanel);
        add(toppanel1_1);
        add(imagelabel);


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
    };
    @Override
    public void updateLabel(boolean check){
        if(check) {
            checkBox1.setText("Area Cleared");
        }else{
            checkBox1.setText("Area Not Cleared");
        }

    }
}
