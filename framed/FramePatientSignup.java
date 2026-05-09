package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FramePatientSignup extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JButton signup,back;
	JLabel FrameTitle,genderl,logol; 
	JLabel firstname, lastname; 
	JLabel age,email;
	JLabel phone, bloodgroup;
	JLabel password, confirmpassword;
	JTextField firstnamefield, lastnamefield;
	JTextField addressfield, emailfield;
	JTextField phonefield, bloodgroupfield;
	JPasswordField passwordfield, confirmpasswordfield;
	JLabel imageLabel;
	ImageIcon image,logo;
	JRadioButton r1;
	Font f1, f2, f3;
	JComboBox gender;
	Color mycolor,buttoncolor;
	
	
	public FramePatientSignup()
	{
		super("Patient Signup");
		this.setSize(800,600);
		panel= new JPanel();
		panel.setLayout(null);
		
		mycolor=new Color(221,237,234);
		buttoncolor=new Color(152,212,202);
		
		f1 = new Font("Times New Roman", Font.PLAIN,30); 
		f2 = new Font("Times New Roman", Font.PLAIN,50);
		f3 = new Font("Times New Roman", Font.ITALIC,30); 
		
		
		firstname= new JLabel("Name*");
		firstname.setBounds(250, 60, 150, 25);
		panel.add(firstname);
		
		firstnamefield=new JTextField();
		firstnamefield.setBounds(250,95,150,25);
		panel.add(firstnamefield);
		
		genderl= new JLabel("Gender*");
		genderl.setBounds(250,130,150, 25);
		panel.add(genderl);
		
		String [] goption=new String[]{"Male","Female","Others"};
		gender=new JComboBox<>(goption);
		gender.setBounds(250,165,150,25);
		panel.add(gender);
		
		phone= new JLabel("Phone*");
		phone.setBounds(250, 200, 150, 25);
		panel.add(phone);
		
		phonefield=new JTextField();
		phonefield.setBounds(250,235,150,25);
		panel.add(phonefield);
		
		password= new JLabel("Password*");
		password.setBounds(250,270,150,25);
		panel.add(password);
		
		passwordfield=new JPasswordField();
		passwordfield.setBounds(250,305,150,25);
		passwordfield.setEchoChar('*');
		panel.add(passwordfield); 
		
		lastname= new JLabel("Username*");
		lastname.setBounds(450,60, 150, 25);
		panel.add(lastname);
		
		lastnamefield=new JTextField();
		lastnamefield.setBounds(450,95,150,25);
		panel.add(lastnamefield);
		
		email= new JLabel("Email(optional)");
		email.setBounds(450,130,150,25);
		panel.add(email);
		
		emailfield=new JTextField();
		emailfield.setBounds(450,165,150,25);
		panel.add(emailfield);
		
		bloodgroup= new JLabel("Blood Group*");
		bloodgroup.setBounds(450,200,150,25);
		panel.add(bloodgroup);
		
		bloodgroupfield=new JTextField();
		bloodgroupfield.setBounds(450,235,150,25);
		panel.add(bloodgroupfield);
		
		confirmpassword= new JLabel("Confirm Password*");
		confirmpassword.setBounds(450,270,150,25);
		panel.add(confirmpassword);
		
		confirmpasswordfield=new JPasswordField();
		confirmpasswordfield.setBounds(450,305,150,25);
		confirmpasswordfield.setEchoChar('*');
		panel.add(confirmpasswordfield);
		
		r1 = new JRadioButton("I agree with the terms and conditions");
		r1.setBounds(320, 350, 250, 20);
		r1.setBackground(mycolor);
		panel.add(r1);
		
        signup=new JButton("Register");
		signup.setBounds(340,380,100,25);
		signup.addMouseListener(this);
		signup.addActionListener(this);
		signup.setBackground(buttoncolor);
		panel.add(signup);
		
		
		back=new JButton("Back");
		back.setBounds(450,380,100, 25);
		back.addMouseListener(this);
		back.addActionListener(this);
		back.setBackground(buttoncolor);
		panel.add(back);
		
		logo=new ImageIcon("logopic 3.png");
		logol=new JLabel(logo);
		logol.setBounds(650,450,100,100);
		panel.add(logol);
		
        image = new ImageIcon("rsz_v870-tang-36.jpg");
		imageLabel = new JLabel(image);
		imageLabel.setBounds(0,0,800,600);
		panel.add(imageLabel);
		
		this.add(panel);
	
	}
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==signup)
		{
			signup.setBackground(Color.WHITE);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(Color.WHITE);
		}
		
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==signup)
		{
			signup.setBackground(buttoncolor);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==signup)
		{	
			String user=firstnamefield.getText();
			String number=phonefield.getText();
			String email=emailfield.getText();
			String name=lastnamefield.getText();
			String pass=passwordfield.getText();
			String conpass=confirmpasswordfield.getText();
			String blood=bloodgroupfield.getText();
			String gender1=(String)gender.getSelectedItem();
			AccountP acc=new AccountP();
			if(user.isEmpty()||number.isEmpty()||email.isEmpty()||name.isEmpty()||pass.isEmpty()||conpass.isEmpty()||blood.isEmpty()||gender1.isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill up the form ");
			}
			else if(acc.getaccount(user,pass)==true)
			{
				JOptionPane.showMessageDialog(null,"name already taken");
			}
			else
			{
				AccountP ap=new AccountP(name,number,email,pass,conpass,gender1,blood,user);
				ap.addpatient();
				JOptionPane.showMessageDialog(null,"successfully registered");
				LoginP lp=new LoginP();
				lp.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(ae.getSource()==back)
		{
			Signup s=new Signup();
			s.setVisible(true);
			this.setVisible(false);
		}
	}
	
}