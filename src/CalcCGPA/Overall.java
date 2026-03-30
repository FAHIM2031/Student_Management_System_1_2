package CalcCGPA;
import java.awt.EventQueue;



import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class Overall extends JFrame{
    static JPanel contentPane;
    static  JTextField textField_n;
    static  JTextField textField_cc;
    static  JTextField textField_ec;
    static  JTextField textField_rn;
    static  JTextField textField_g;
    static JTextField textFieldname1;
    static JTextField textFieldname2;
    static JTextField textFieldname3;
    static JTextField textFieldname4;
    static JTextField textFieldname5;
    static JTextField textFieldname6;
    static JTextField textFieldname7;
    static JTextField textFieldname8;
    static JTextField textFieldname9;
    static JTextField textFieldname10;
    static JTextField textFieldname11;
    static JTextField textFieldname12;
    static JTextField textFieldname13;
    static JTextField textFieldname14;
    static JTextField textFieldname15;
    static JTextField textFieldname16;
    static JTextField textFieldname17;
    static JTextField textFieldname18;
    static JTextField textFieldname19;
    static JTextField textFieldname20;
    static JTextField textFieldname21;
    static JTextField textFieldname22;
    static JTextField textFieldname23;
    static JTextField textFieldname24;
    static JTextField textFieldname25;
    static JTextField textFieldname26;
	static JTextField textFieldname500;





    public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Overall frame = new Overall();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

    public Overall()
    {
        setTitle("Login Panel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 908, 497);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
         
        JLabel lblNewLabel = new JLabel("   Overall Result");
		lblNewLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
		lblNewLabel.setBounds(310, 10, 624, 40);
		contentPane.add(lblNewLabel);

        JLabel lblNewLabelsn = new JLabel("   Student Name");
		lblNewLabelsn.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelsn.setBounds(100, 50, 200, 30);
		contentPane.add(lblNewLabelsn);

        JLabel lblNewLabelcc = new JLabel("   Class Code");
		lblNewLabelcc.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelcc.setBounds(100, 80, 200, 30);
		contentPane.add(lblNewLabelcc);

        JLabel lblNewLabeler = new JLabel("   Exam Roll");
		lblNewLabeler.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabeler.setBounds(100, 110, 200, 30);
		contentPane.add(lblNewLabeler);

        JLabel lblNewLabelcgpa = new JLabel("CGPA");
		lblNewLabelcgpa.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelcgpa.setBounds(580, 110, 200, 30);
		contentPane.add(lblNewLabelcgpa);

        JLabel lblNewLabelrn = new JLabel("   Reg Number");
		lblNewLabelrn.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelrn.setBounds(100, 140, 200, 30);
		contentPane.add(lblNewLabelrn);

        JLabel lblNewLabelg = new JLabel("   Gender");
		lblNewLabelg.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelg.setBounds(100, 170, 200, 30);
		contentPane.add(lblNewLabelg);
	
		JLabel lblNewLabelp1= new JLabel("Electonic Device and circuit");
		lblNewLabelp1.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp1.setBounds(130, 240, 250, 30);
		contentPane.add(lblNewLabelp1);

		JLabel lblNewLabelp2 = new JLabel("Object Oriented Programming");
		lblNewLabelp2.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp2.setBounds(130, 270, 250, 30);
		contentPane.add(lblNewLabelp2);

		JLabel lblNewLabelp3 = new JLabel("Linear Aljebra ");
		lblNewLabelp3.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp3.setBounds(130, 300, 250, 30);
		contentPane.add(lblNewLabelp3);

		JLabel lblNewLabelp4 = new JLabel("Discreate mathematics ");
		lblNewLabelp4.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp4.setBounds(130, 330, 250, 30);
		contentPane.add(lblNewLabelp4);

		JLabel lblNewLabelp5 = new JLabel(" Bangladesh Studies ");
		lblNewLabelp5.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp5.setBounds(130, 360, 250, 30);
		contentPane.add(lblNewLabelp5);

		JLabel lblNewLabelp6 = new JLabel("Electronic Device and circuit lab");
		lblNewLabelp6.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp6.setBounds(130, 390, 250, 30);
		contentPane.add(lblNewLabelp6);

		JLabel lblNewLabelp7 = new JLabel("Object Oriented Programming lab");
		lblNewLabelp7.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp7.setBounds(130, 420, 250, 30);
		contentPane.add(lblNewLabelp7);

		JLabel lblNewLabelp8 = new JLabel("Project Work");
		lblNewLabelp8.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
		lblNewLabelp8.setBounds(130, 450, 250, 30);
		contentPane.add(lblNewLabelp8);



        textField_n = new JTextField();
		textField_n.setBounds(300, 50, 250, 30);
		contentPane.add(textField_n);
		textField_n.setColumns(10);

        textField_cc = new JTextField();
		textField_cc.setBounds(300, 80, 250, 30);
		contentPane.add(textField_cc);
		textField_cc.setColumns(10);

        textField_ec = new JTextField();
		textField_ec.setBounds(300, 110, 250, 30);
		contentPane.add(textField_ec);
		textField_ec.setColumns(10);

        textField_rn = new JTextField();
		textField_rn.setBounds(300, 140, 250, 30);
		contentPane.add(textField_rn);
		textField_rn.setColumns(10);

        textField_g = new JTextField();
		textField_g.setBounds(300, 170, 250, 30);
		contentPane.add(textField_g);
		textField_g.setColumns(10);



        /*JLabel lblNewLabelno = new JLabel("Name");
		lblNewLabelno.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelno.setBounds(10, 200, 100, 30);
		contentPane.add(lblNewLabelno);

        JLabel lblNewLabelcno = new JLabel("Reg num");
		lblNewLabelcno.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelcno.setBounds(140, 200, 110, 30);
		contentPane.add(lblNewLabelcno);


        JLabel lblNewLabelero = new JLabel("Exam Roll");
		lblNewLabelero.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelero.setBounds(300, 200, 100, 30);
		contentPane.add(lblNewLabelero);*/

        JLabel lblNewLabelrno = new JLabel("CourceNO");
		lblNewLabelrno.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelrno.setBounds(150, 200, 110, 30);
		contentPane.add(lblNewLabelrno);

        JLabel lblNewLabelmo = new JLabel("Marks");
		lblNewLabelmo.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelmo.setBounds(600, 200, 100, 30);
		contentPane.add(lblNewLabelmo);

        JLabel lblNewLabelgo = new JLabel("Grade");
		lblNewLabelgo.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelgo.setBounds(750, 200, 100, 30);
		contentPane.add(lblNewLabelgo);

        /*JLabel lblNewLabelcg = new JLabel("CGPA");
		lblNewLabelcg.setFont(new Font("Microsoft YaHei", Font.BOLD, 20));
		lblNewLabelcg.setBounds(900, 200, 100, 30);
		contentPane.add(lblNewLabelcg);*/


        /*textFieldname26 = new JTextField();
		textFieldname26.setBounds(10, 240, 70, 150);
		contentPane.add(textFieldname26);
		textFieldname26.setColumns(10);*/

        /*textFieldname1 = new JTextField();
		textFieldname1.setBounds(140, 240, 70, 150);
		contentPane.add(textFieldname1);
		textFieldname1.setColumns(10);

        textFieldname2 = new JTextField();
		textFieldname2.setBounds(300, 240, 70, 150);
		contentPane.add(textFieldname2);
		textFieldname2.setColumns(10);

        textFieldname3 = new JTextField();
		textFieldname3.setBounds(430, 240, 70, 20);
		contentPane.add(textFieldname3);
		textFieldname3.setColumns(10);

        textFieldname4= new JTextField();
		textFieldname4.setBounds(430, 270, 70, 20);
		contentPane.add(textFieldname4);
		textFieldname4.setColumns(10);

        textFieldname5 = new JTextField();
		textFieldname5.setBounds(430, 300, 70, 20);
		contentPane.add(textFieldname5);
		textFieldname5.setColumns(10);

        textFieldname6 = new JTextField();
		textFieldname6.setBounds(430, 330, 70, 20);
		contentPane.add(textFieldname6);
		textFieldname6.setColumns(10);

        textFieldname7 = new JTextField();
		textFieldname7.setBounds(430, 360, 70, 20);
		contentPane.add(textFieldname7);
		textFieldname7.setColumns(10);

        textFieldname8 = new JTextField();
		textFieldname8.setBounds(430, 390, 70, 20);
		contentPane.add(textFieldname8);
		textFieldname8.setColumns(10);

        textFieldname9 = new JTextField();
		textFieldname9.setBounds(430, 420, 70, 20);
		contentPane.add(textFieldname9);
		textFieldname9.setColumns(10);*/

        textFieldname10 = new JTextField();
		textFieldname10.setBounds(750, 240, 70, 20);
		contentPane.add(textFieldname10);
		textFieldname10.setColumns(10);

        textFieldname11 = new JTextField();
		textFieldname11.setBounds(750, 270, 70, 20);
		contentPane.add(textFieldname11);
		textFieldname11.setColumns(10);

        textFieldname12 = new JTextField();
		textFieldname12.setBounds(750, 300, 70, 20);
		contentPane.add(textFieldname12);
		textFieldname12.setColumns(10);

        textFieldname13 = new JTextField();
		textFieldname13.setBounds(750, 330, 70, 20);
		contentPane.add(textFieldname13);
		textFieldname13.setColumns(10);

        textFieldname14 = new JTextField();
		textFieldname14.setBounds(750, 360, 70, 20);
		contentPane.add(textFieldname14);
		textFieldname14.setColumns(10);

        textFieldname15 = new JTextField();
		textFieldname15.setBounds(750, 390, 70, 20);
		contentPane.add(textFieldname15);
		textFieldname15.setColumns(10);

        textFieldname16 = new JTextField();
		textFieldname16.setBounds(750, 420, 70, 20);
		contentPane.add(textFieldname16);
		textFieldname16.setColumns(10);

		textFieldname500 = new JTextField();
		textFieldname500.setBounds(750, 450, 70, 20);
		contentPane.add(textFieldname500);
		textFieldname500.setColumns(10);

        /*textFieldname17 = new JTextField();
		textFieldname17.setBounds(900, 240, 70, 150);
		contentPane.add(textFieldname17);
		textFieldname17.setColumns(10);*/

        textFieldname18 = new JTextField();
		textFieldname18.setBounds(600, 240, 70, 20);
		contentPane.add(textFieldname18);
		textFieldname18.setColumns(10);

        textFieldname19 = new JTextField();
		textFieldname19.setBounds(600, 270, 70, 20);
		contentPane.add(textFieldname19);
		textFieldname19.setColumns(10);

        textFieldname20 = new JTextField();
		textFieldname20.setBounds(600, 300, 70, 20);
		contentPane.add(textFieldname20);
		textFieldname20.setColumns(10);

        textFieldname21 = new JTextField();
		textFieldname21.setBounds(600, 330, 70, 20);
		contentPane.add(textFieldname21);
		textFieldname21.setColumns(10);

        textFieldname22 = new JTextField();
		textFieldname22.setBounds(600, 360, 70, 20);
		contentPane.add(textFieldname22);
		textFieldname22.setColumns(10);

        textFieldname23 = new JTextField();
		textFieldname23.setBounds(600, 390, 70, 20);
		contentPane.add(textFieldname23);
		textFieldname23.setColumns(10);

        textFieldname24 = new JTextField();
		textFieldname24.setBounds(600, 420, 70, 20);
		contentPane.add(textFieldname24);
		textFieldname24.setColumns(10);


        textFieldname25 = new JTextField();
		textFieldname25.setBounds(650, 40, 100, 150);
		contentPane.add(textFieldname25);
		textFieldname25.setColumns(10);
         

		
				


    }

    

}
