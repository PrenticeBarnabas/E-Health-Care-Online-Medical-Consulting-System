package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class DoctorSignup extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel name,email,regno,department,chamber,qualification,specialat,username,pass,conpass,imgl,logol;
	JTextField namef,emailf,regof,chamberf,qualificationf,usernamef;
	JPasswordField passf,conpassf;
	JComboBox departmentc,specialatc;
	JRadioButton terms;
	JButton next,back;
	Color buttoncolor,mycolor;
	ImageIcon bg,logo;
	public DoctorSignup()
	{
		super("Doctor Signup");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		buttoncolor=new Color(152,212,202);
		mycolor=new Color(221,237,234);
		
		name=new JLabel("Name*");
		name.setBounds(250,50,150,25);
		panel.add(name);
		
		namef=new JTextField();
		namef.setBounds(250,85,150,25);
		panel.add(namef);
		
		email=new JLabel("Email(optional)");
		email.setBounds(250,120,150,25);
		panel.add(email);
		
		emailf=new JTextField();
		emailf.setBounds(250,155,150,25);
		panel.add(emailf);
		
		regno=new JLabel("Reg No.*");
		regno.setBounds(250,190,150,25);
		panel.add(regno);
		
		regof=new JTextField ();
		regof.setBounds(250,225,150,25);
		panel.add(regof);
		
		department=new JLabel("Department*");
		department.setBounds(250,260,150,25);
		panel.add(department);
		
		String dep[]={"Anesthetics","Cardiology","Ear,Nose and Throat(ENT)","Gynecology","General Surgery","Medicine","Neurology","Orthopedics","Sexual Health","Urology"};
		departmentc=new JComboBox<>(dep);
		departmentc.setBounds(250,295,150,25);
		panel.add(departmentc);
		
		chamber=new JLabel("Chamber (optional)");
		chamber.setBounds(250,330,150,25);
		panel.add(chamber);
		
		chamberf=new JTextField();
		chamberf.setBounds(250,365,150,25);
		panel.add(chamberf);
		
		qualification=new JLabel("Qualification*");
		qualification.setBounds(450,50,150,25);
		panel.add(qualification);
		
		qualificationf=new JTextField();
		qualificationf.setBounds(450,85,150,25);
		panel.add(qualificationf);
		
		specialat=new JLabel("Special At*");
		specialat.setBounds(450,120,150,25);
		panel.add(specialat);
		
		String special[]={"Anesthetics","Cardiology","Ear,Nose and Throat(ENT)","Gynecology","General Surgery","Medicine","Neurology","Orthopedics","Sexual Health","Urology"};
		specialatc=new JComboBox<>(special);
		specialatc.setBounds(450,155,150,25);
		panel.add(specialatc);
		
		username=new JLabel("User Name*");
		username.setBounds(450,190,150,25);
		panel.add(username);
		
		usernamef=new JTextField();
		usernamef.setBounds(450,225,150,25);
		panel.add(usernamef);
		
		pass=new JLabel("Password*");
		pass.setBounds(450,260,150,25);
		panel.add(pass);
		
		passf=new JPasswordField();
		passf.setBounds(450,295,150,25);
		passf.setEchoChar('*');
		panel.add(passf);
		
		conpass=new JLabel("Confirm Password*");
		conpass.setBounds(450,330,150,25);
		panel.add(conpass);
		
		conpassf=new JPasswordField();
		conpassf.setBounds(450,365,150,25);
		conpassf.setEchoChar('*');
		panel.add(conpassf);
		
		terms=new JRadioButton("I agree with the terms and conditions");
		terms.addMouseListener(this);
		terms.addActionListener(this);
		terms.setBounds(300,410,280,25);
		terms.setBackground(mycolor);
		panel.add(terms);
		
		next=new JButton("Register");
		next.setBounds(295,455,120,25);
		next.addMouseListener(this);
		next.addActionListener(this);
		next.setBackground(buttoncolor);
		panel.add(next);
		
		back=new JButton("Back");
		back.setBounds(425,455,120,25);
		back.addMouseListener(this);
		back.addActionListener(this);
		back.setBackground(buttoncolor);
		panel.add(back);
		
		logo=new ImageIcon("logopic 3.png");
		logol=new JLabel(logo);
		logol.setBounds(650,450,100,100);
		panel.add(logol);
		
		bg=new ImageIcon("rsz_v870-tang-36.jpg");
		imgl=new JLabel(bg);
		imgl.setBounds(0,0,800,600);
		panel.add(imgl);
		
		
		this.add(panel);
	}
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==next)
		{
			next.setBackground(Color.WHITE);
			
		}
		else if(me.getSource()==back)
		{
			back.setBackground(Color.WHITE);
		}			
			
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==next)
		{
			next.setBackground(buttoncolor);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==next)
		{	String name1=namef.getText();
			String email1=emailf.getText();
			String regno1=regof.getText();
			String dep1=(String)departmentc.getSelectedItem();
			String chamber1=chamberf.getText();
			String specialat1=(String)specialatc.getSelectedItem();
			String username1=usernamef.getText();
			String pass1=passf.getText();
			String conpass1=conpass.getText();
			String qualification1=qualificationf.getText();
			
			Accounts acc=new Accounts();
			
			if(name1.isEmpty()||email1.isEmpty()||regno1.isEmpty()||dep1.isEmpty()||chamber1.isEmpty()||specialat1.isEmpty()||username1.isEmpty()||pass1.isEmpty()||conpass1.isEmpty()||qualification1.isEmpty())
			{
				JOptionPane.showMessageDialog(null,"Fill up the form");
			}
			
			else if(acc.getAccount(username1,pass1)==true)
			{
				JOptionPane.showMessageDialog(null,"name already taken");
			}
			else 
			{
				Accounts acc1=new Accounts(username1,chamber1,email1,pass1,name1,dep1,regno1,qualification1,specialat1);
				acc1.addDoc();
				JOptionPane.showMessageDialog(null,"Successfully Registered");
				Login l1=new Login();
				l1.setVisible(true);
				this.setVisible(false);
			}
			
		}
		else if(ae.getSource()==back)
		{
			Signup s1=new Signup();
			s1.setVisible(true);
			this.setVisible(false);
		}
	}
}