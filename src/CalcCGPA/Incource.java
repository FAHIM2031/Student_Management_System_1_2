package CalcCGPA;

import javax.swing.JFrame;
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
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class Incource extends JFrame {
    private JPanel contentPane;
    private static JTextField textField;
	private static JTextField textField_1;
	private static JTextField textField_2;
	private static JTextField textField_3;
	private static JTextField textField_4;
	private static JTextField textField_5;
	private static JTextField textField_6;
	private static JTextField textField_7;
	private static JTextField textField_8;
	private static JTextField textField_9;
	private static JTextField textField_10;
    private static JTextField textField_11;
	private static JTextField textField_12;
	private static JTextField textField_13;
	private static JTextField textField_14;
	private static JTextField textField_16;
	private static JTextField textField_17;
	private static JTextField textField_18;
	private static JTextField textField_19;
	private static JTextField textField_20;
    private static JTextField textField_200;
    private static JTextField textField_201;
    private static JTextField textField_21;
	private static JTextField textField_22;
	private static JTextField textField_23;
	private static JTextField textField_24;
	private static JTextField textField_25;
	private static JTextField textField_26;
	private static JTextField textField_27;
	private static JTextField textField_28;
	private static JTextField textField_29;
	private static JTextField textField_30;
    private static JTextField textField_15;
	private static JTextField textField_202;
	private static JTextField textField_203;
	private static JTextField textField_204;
	private static JTextField textField_205;
	private static JTextField textField_206;
	private static JTextField textField_207;
	private static JTextField textField_208;



    public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Incource frame = new Incource();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

    public Incource()
    {
        setTitle("CGPA Calculation,1st year 2nd semester Exam committee,IIT-JU.");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1125, 519);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("   Incource number calculation");
		lblNewLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 35));
		lblNewLabel.setBounds(210, 10, 624, 40);
		contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("ICT-1201");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1.setBounds(25, 127, 65, 30);
		contentPane.add(lblNewLabel_1);

        JLabel lblNewLabel_1_1 = new JLabel("ICT-1203");
		lblNewLabel_1_1.setBackground(new Color(255, 255, 255));
		lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_1.setBounds(25, 167, 65, 30);
		contentPane.add(lblNewLabel_1_1);

        JLabel lblNewLabel_1_2 = new JLabel("   ICT-1205");
		lblNewLabel_1_2.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_2.setBounds(10, 207, 104, 30);
		contentPane.add(lblNewLabel_1_2);

        JLabel lblNewLabel_1_3 = new JLabel("   ICT-1207");
		lblNewLabel_1_3.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_3.setBounds(10, 247, 104, 30);
		contentPane.add(lblNewLabel_1_3);
		
        JLabel lblNewLabel_1_4 = new JLabel("   ICT-1209");
		lblNewLabel_1_4.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_4.setBounds(10, 287, 104, 30);
		contentPane.add(lblNewLabel_1_4);

        JLabel lblNewLabel_1_5 = new JLabel("   ICT-1202");
		lblNewLabel_1_5.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_5.setBounds(10, 327, 104, 30);
		contentPane.add(lblNewLabel_1_5);

        JLabel lblNewLabel_1_6 = new JLabel("   ICT-1204");
		lblNewLabel_1_6.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1_6.setBounds(10, 367, 104, 30);
		contentPane.add(lblNewLabel_1_6);

        textField = new JTextField();
		textField.setBounds(124, 137, 96, 20);
		contentPane.add(textField);
		textField.setColumns(10);

        textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(124, 177, 96, 20);
		contentPane.add(textField_1);
		

        textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(124, 215, 96, 20);
		contentPane.add(textField_2);

        textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(124, 255, 96, 20);
		contentPane.add(textField_3);

        textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(124, 294, 96, 20);
		contentPane.add(textField_4);

        textField_5 = new JTextField();
		textField_5.setColumns(10);
		textField_5.setBounds(124, 335, 96, 20);
		contentPane.add(textField_5);

        textField_6 = new JTextField();
		textField_6.setColumns(10);
		textField_6.setBounds(124, 375, 96, 20);
		contentPane.add(textField_6);

        JLabel lblNewLabelatta = new JLabel(" CT-01");
		lblNewLabelatta.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblNewLabelatta.setBounds(142, 94, 59, 30);
		contentPane.add(lblNewLabelatta);

		JLabel lblNewLabelatte = new JLabel("Attendence & assignment");
		lblNewLabelatte.setFont(new Font("Times New Roman", Font.BOLD, 10));
		lblNewLabelatte.setBounds(450, 94, 150, 30);
		contentPane.add(lblNewLabelatte);

		JLabel lblNewLabelu = new JLabel("  Incource Mark");
		lblNewLabelu.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblNewLabelu.setBounds(590, 94, 150, 30);
		contentPane.add(lblNewLabelu);

        textField_8 = new JTextField();
		textField_8.setColumns(10);
		textField_8.setBounds(230, 137, 96, 20);
		contentPane.add(textField_8);

        textField_9 = new JTextField();
		textField_9.setColumns(10);
		textField_9.setBounds(230, 177, 96, 20);
		contentPane.add(textField_9);

        textField_10 = new JTextField();
		textField_10.setColumns(10);
		textField_10.setBounds(230, 215, 96, 20);
		contentPane.add(textField_10);

        textField_11 = new JTextField();
		textField_11.setColumns(10);
		textField_11.setBounds(230, 255, 96, 20);
		contentPane.add(textField_11);

        textField_12 = new JTextField();
		textField_12.setColumns(10);
		textField_12.setBounds(230, 294, 96, 20);
		contentPane.add(textField_12);

        textField_13 = new JTextField();
		textField_13.setColumns(10);
		textField_13.setBounds(230, 335, 96, 20);
		contentPane.add(textField_13);

        textField_14 = new JTextField();
		textField_14.setColumns(10);
		textField_14.setBounds(230, 375, 96, 20);
		contentPane.add(textField_14);

        textField_16 = new JTextField();
		textField_16.setColumns(10);
		textField_16.setBounds(336, 137, 96, 20);
		contentPane.add(textField_16);

        textField_17 = new JTextField();
		textField_17.setColumns(10);
		textField_17.setBounds(336, 177, 96, 20);
		contentPane.add(textField_17);

        textField_18 = new JTextField();
		textField_18.setColumns(10);
		textField_18.setBounds(336, 215, 96, 20);
		contentPane.add(textField_18);

        textField_19 = new JTextField();
		textField_19.setColumns(10);
		textField_19.setBounds(336, 255, 96, 20);
		contentPane.add(textField_19);

        textField_20 = new JTextField();
		textField_20.setColumns(10);
		textField_20.setBounds(336, 294, 96, 20);
		contentPane.add(textField_20);

        textField_200 = new JTextField();
		textField_200.setColumns(10);
		textField_200.setBounds(336, 333, 96, 20);
		contentPane.add(textField_200);

        textField_201 = new JTextField();
		textField_201.setColumns(10);
		textField_201.setBounds(336, 374, 96, 20);
		contentPane.add(textField_201);

		textField_202 = new JTextField();
		textField_202.setColumns(10);
		textField_202.setBounds(463, 137, 96, 20);
		contentPane.add(textField_202);


		textField_203 = new JTextField();
		textField_203.setColumns(10);
		textField_203.setBounds(463, 177, 96, 20);
		contentPane.add(textField_203);


		textField_204 = new JTextField();
		textField_204.setColumns(10);
		textField_204.setBounds(463, 215, 96, 20);
		contentPane.add(textField_204);

		textField_205 = new JTextField();
		textField_205.setColumns(10);
		textField_205.setBounds(463, 255, 96, 20);
		contentPane.add(textField_205);

		textField_206 = new JTextField();
		textField_206.setColumns(10);
		textField_206.setBounds(463, 294, 96, 20);
		contentPane.add(textField_206);

		textField_207 = new JTextField();
		textField_207.setColumns(10);
		textField_207.setBounds(463, 333, 96, 20);
		contentPane.add(textField_207);

		textField_208 = new JTextField();
		textField_208.setColumns(10);
		textField_208.setBounds(463, 374, 96, 20);
		contentPane.add(textField_208);
		
        //result
		
        textField_15 = new JTextField();
		textField_15.setBackground(new Color(255, 255, 255));
		textField_15.setColumns(10);
		textField_15.setBounds(590, 137, 100, 20);
		contentPane.add(textField_15);

        textField_21 = new JTextField();
		textField_21.setColumns(10);
		textField_21.setBounds(590, 177, 100, 20);
		contentPane.add(textField_21);

        textField_22 = new JTextField();
		textField_22.setColumns(10);
		textField_22.setBounds(590, 215, 100, 20);
		contentPane.add(textField_22);

        textField_23 = new JTextField();
		textField_23.setColumns(10);
		textField_23.setBounds(590, 255, 100, 20);
		contentPane.add(textField_23);

        textField_24 = new JTextField();
		textField_24.setColumns(10);
		textField_24.setBounds(590, 294, 100, 20);
		contentPane.add(textField_24);

        textField_25 = new JTextField();
		textField_25.setColumns(10);
		textField_25.setBounds(590, 333, 100, 20);
		contentPane.add(textField_25);

        textField_26 = new JTextField();
		textField_26.setColumns(10);
		textField_26.setBounds(590, 372, 100, 20);
		contentPane.add(textField_26);
		

        JButton btnNewButton = new JButton("AVG");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

                String edcIns=textField.getText();
				String oopIns=textField_1.getText();
				String dmIns=textField_2.getText();
				String laIns=textField_3.getText();
				String bsIns=textField_4.getText();
				String ooplabIns=textField_5.getText();
				String edclabIns=textField_6.getText();

                int edcIn=Integer.parseInt(edcIns);
				int oopIn=Integer.parseInt(oopIns);
				int dmIn=Integer.parseInt(dmIns);
				int laIn=Integer.parseInt(laIns);
				int bsIn=Integer.parseInt(bsIns);
				int ooplabIn=Integer.parseInt(ooplabIns);
				int edclabIn=Integer.parseInt(edclabIns);

                String edc1s=textField_8.getText();
				String oop1s=textField_9.getText();
				String dm1s=textField_10.getText();
				String la1s=textField_11.getText();
				String bs1s=textField_12.getText();
				String ooplab1s=textField_13.getText();
				String edclab1s=textField_14.getText();

                int edc1=Integer.parseInt(edc1s);
				int oop1=Integer.parseInt(oop1s);
				int dm1=Integer.parseInt(dm1s);
				int la1=Integer.parseInt(la1s);
				int bs1=Integer.parseInt(bs1s);
				int ooplab1=Integer.parseInt(ooplab1s);
				int edclab1=Integer.parseInt(edclab1s);


                String edc2s=textField_16.getText();
				String oop2s=textField_17.getText();
				String dm2s=textField_18.getText();
				String la2s=textField_19.getText();
				String bs2s=textField_20.getText();
                String ooplab2s=textField_200.getText();
                String edclab2s=textField_201.getText();

                int edc2=Integer.parseInt(edc2s);
			    int oop2=Integer.parseInt(oop2s);
				int dm2=Integer.parseInt(dm2s);
				int la2=Integer.parseInt(la2s);
				int bs2=Integer.parseInt(bs2s);
                int ooplab2=Integer.parseInt(ooplab2s);
                int edclab2=Integer.parseInt(edclab2s);


				String ass1s=textField_202.getText();
				String ass2s=textField_203.getText();
				String ass3s=textField_204.getText();
				String ass4s=textField_205.getText();
				String ass5s=textField_206.getText();
				String ass6s=textField_207.getText();
				String ass7s=textField_208.getText();


				int ass1=Integer.parseInt(ass1s);
			    int ass2=Integer.parseInt(ass2s);
				int ass3=Integer.parseInt(ass3s);
				int ass4=Integer.parseInt(ass4s);
				int ass5=Integer.parseInt(ass5s);
                int ass6=Integer.parseInt(ass6s);
                int ass7=Integer.parseInt(ass7s);


                int edco,oopo,dmo,lao,bso,ooplo,edclo;

                //String edc3s=textField_15.getText();
					//double edc3=Double.parseDouble(edc3s);
                    edco=(edcIn+edc1+edc2)/3;
                    textField_15.setText(Integer.toString(Math.abs(edco*2+ass1)));

                    //String oop3s=textField_21.getText();
					//double oop3=Double.parseDouble(oop3s);
                    oopo=(oop1+oop2+oopIn)/3;
                    textField_21.setText(Integer.toString(Math.abs(oopo*2+ass2)));


                    dmo=(dm1+dm2+dmIn)/3;
                    textField_22.setText(Integer.toString(Math.abs(dmo*2+ass3)));


                    lao=(la1+la2+laIn)/3;
                    textField_23.setText(Integer.toString(Math.abs(lao*2+ass4)));


                    bso=(bs1+bs2+bsIn)/3;
                    textField_24.setText(Integer.toString(Math.abs(bso*2+ass5)));

                    ooplo=(ooplab1+ooplab2+ooplabIn)/3;
                    textField_25.setText(Integer.toString(Math.abs(ooplo*2+ass6)));


                    edclo=(edclab1+edclab2+edclabIn)/3;
                    textField_26.setText(Integer.toString(Math.abs(edclo*2+ass7)));







            }
        });
        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBackground(new Color(0, 204, 51));
		btnNewButton.setBounds(725, 240, 100, 40);
		contentPane.add(btnNewButton);

		JLabel lblNewLabel_8 = new JLabel("    CT-02");
		lblNewLabel_8.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_8.setBounds(230, 94, 90, 30);
		contentPane.add(lblNewLabel_8);

		JLabel lblNewLabel_8_1 = new JLabel("CT-03");
		lblNewLabel_8_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_8_1.setBounds(342, 94, 90, 30);
		contentPane.add(lblNewLabel_8_1);
		
		JButton btnNewButton2 = new JButton("Save & Next");
		btnNewButton2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				Result rs=new Result();
				Result.textField.setText(Incource.textField_15.getText());
				Result.textField_1.setText(Incource.textField_21.getText());
				Result.textField_2.setText(Incource.textField_22.getText());
				Result.textField_3.setText(Incource.textField_23.getText());
				Result.textField_4.setText(Incource.textField_24.getText());
				Result.textField_5.setText(Incource.textField_25.getText());
				Result.textField_6.setText(Incource.textField_26.getText());
				rs.setVisible(true);

			}
		});

		btnNewButton2.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton2.setBackground(new Color(0, 204, 51));
		btnNewButton2.setBounds(850, 150, 200, 80);
		contentPane.add(btnNewButton2);


		JButton btnNewButtonr = new JButton("Reset");
		btnNewButtonr.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				new Incource().setVisible(true);
				dispose();
			}
		});
		btnNewButtonr.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 20));
		btnNewButtonr.setBackground(new Color(102, 153, 255));
		btnNewButtonr.setBounds(850, 280, 200, 61);
		contentPane.add(btnNewButtonr);
    }
	
	
    
}
