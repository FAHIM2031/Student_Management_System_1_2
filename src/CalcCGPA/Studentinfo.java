package CalcCGPA;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Studentinfo extends JFrame{
    private JPanel contentPane;
    static JTextField textField_n;
    static JTextField textField_cc;
    static JTextField textField_ec;
    static JTextField textField_rn;
    static JTextField textField_g;
    public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Studentinfo frame = new Studentinfo();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

    public Studentinfo()
    {
        setTitle("CGPA Calculation,1st year 2nd semester Exam committee,IIT-JU.");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1125, 519);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
        JLabel lblNewLabelp = new JLabel("");
		Image img=new ImageIcon(this.getClass().getResource("/JUlg2.png")).getImage();
		lblNewLabelp.setIcon(new ImageIcon(img));
		lblNewLabelp.setBounds(50, 130, 256, 251);
		contentPane.add(lblNewLabelp);

        JLabel lblNewLabel = new JLabel("   Student Information");
		lblNewLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
		lblNewLabel.setBounds(310, 10, 624, 40);
		contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Name");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1.setBounds(350, 150, 100, 30);
		contentPane.add(lblNewLabel_1);

        JLabel lblNewLabel_1_1 = new JLabel("Class Code");
		lblNewLabel_1_1.setBackground(new Color(255, 255, 255));
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_1.setBounds(350, 200, 100, 30);
		contentPane.add(lblNewLabel_1_1);

        JLabel lblNewLabel_1_2 = new JLabel("Exam Roll");
		lblNewLabel_1_2.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_2.setBounds(350, 250, 100, 30);
		contentPane.add(lblNewLabel_1_2);

        JLabel lblNewLabel_1_3 = new JLabel("Reg Number");
		lblNewLabel_1_3.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_3.setBounds(350, 300, 100, 30);
		contentPane.add(lblNewLabel_1_3);

        JLabel lblNewLabel_1_4 = new JLabel(" Gender");
		lblNewLabel_1_4.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_4.setBounds(350, 350, 100, 30);
		contentPane.add(lblNewLabel_1_4);

        textField_n = new JTextField();
		textField_n.setBounds(500, 150, 250, 30);
		contentPane.add(textField_n);
		textField_n.setColumns(10);

        textField_cc = new JTextField();
		textField_cc.setBounds(500, 200, 250, 30);
		contentPane.add(textField_cc);
		textField_cc.setColumns(10);

        textField_ec = new JTextField();
        
		textField_ec.setBounds(500, 250, 250, 30);
		contentPane.add(textField_ec);
		textField_ec.setColumns(10);

        textField_rn = new JTextField();
		textField_rn.setBounds(500, 300, 250, 30);
		contentPane.add(textField_rn);
		textField_rn.setColumns(10);

        textField_g = new JTextField();
		textField_g.setBounds(500, 350, 250, 30);
		contentPane.add(textField_g);
		textField_g.setColumns(10);

        JButton login = new JButton("Next");
		login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                new Incource().setVisible(true);
                
            }
        });
        login.setFont(new Font("Tahoma", Font.BOLD, 18));
		login.setBounds(800, 180, 200, 80);
        login.setBackground(new Color(0, 204, 51));
		contentPane.add(login);

        JButton btnNewButtonr = new JButton("Reset");
		btnNewButtonr.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				new Studentinfo().setVisible(true);
				dispose();
			}
		});
		btnNewButtonr.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		btnNewButtonr.setBackground(new Color(102 ,153, 255));
		btnNewButtonr.setBounds(800, 280, 200, 61);
		contentPane.add(btnNewButtonr);

		/*JButton btnNewButtonri = new JButton("Save");
		btnNewButtonri.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Overall si=new Overall();
				Overall.textField_n.setText(Studentinfo.textField_n.getText());
				Overall.textField_cc.setText(Studentinfo.textField_cc.getText());
				Overall.textField_ec.setText(Studentinfo.textField_ec.getText());
				Overall.textField_rn.setText(Studentinfo.textField_rn.getText());
				Overall.textField_g.setText(Studentinfo.textField_g.getText());
				si.setVisible(true);
				//new Incource().setVisible(true);

			}
		});
		btnNewButtonri.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		btnNewButtonri.setBounds(800, 110, 200, 61);
		contentPane.add(btnNewButtonri);*/
    }
    
}
