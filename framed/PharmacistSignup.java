package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class PharmacistSignup extends JFrame implements MouseListener,ActionListener
{	JPanel panel;
	JLabel name,email,tradereg,pass,conpass,number,address,bgl,logol,fillup;
	JTextField namef,emailf,tradef,addressf,numberf;
	JPasswordField passf,conpassf;
	ImageIcon bg,logo;
	Color mycolor,buttoncolor;
	Font myfont;
	JButton reg,back;
	JRadioButton terms;
	public PharmacistSignup()
	{
		super("Pharmacist Signup Page");
		this.setSize(800,630);
		panel=new JPanel();
		panel.setLayout(null);
		
		buttoncolor=new Color(152,212,202);
		mycolor=new Color(221,237,234);
		myfont=new Font("Times New Roman",Font.PLAIN,15);
		
		fillup=new JLabel("Fill Up The Form");
		fillup.setBounds(300,5,200,25);
		fillup.setFont(myfont);
		panel.add(fillup);
		
		name=new JLabel("Name*");
		name.setBounds(220,45,100,25);
		name.setFont(myfont);
		panel.add(name);
		
		namef=new JTextField();
		namef.setBounds(220,80,200,25);
		panel.add(namef);
		
		email=new JLabel("Email(optional)");
		email.setBounds(220,115,100,25);
		email.setFont(myfont);
		panel.add(email);
		
		emailf=new JTextField();
		emailf.setBounds(220,150,200,25);
		panel.add(emailf);
		
		number=new JLabel("Number*");
		number.setBounds(220,185,100,25);
		number.setFont(myfont);
		panel.add(number);
		
		numberf=new JTextField();
		numberf.setBounds(220,220,200,25);
		panel.add(numberf);
		
		address=new JLabel("Address");
		address.setBounds(220,255,200,25);
		address.setFont(myfont);
		panel.add(address);

		addressf=new JTextField();
		addressf.setBounds(220,290,200,25);
		panel.add(addressf);
		
		tradereg=new JLabel("Trade Reg*");
		tradereg.setBounds(220,315,150,25);
		tradereg.setFont(myfont);
		panel.add(tradereg);
		
		tradef=new JTextField();
		tradef.setBounds(220,350,200,25);
		panel.add(tradef);
		
		pass=new JLabel("Password*");
		pass.setBounds(220,385,100,25);
		pass.setFont(myfont);
		panel.add(pass);
		
		passf=new JPasswordField();
		passf.setBounds(220,420,200,25);
		passf.setEchoChar('*');
		panel.add(passf);
		
		conpass=new JLabel("Confirm Password*");
		conpass.setBounds(220,455,150,25);
		conpass.setFont(myfont);
		panel.add(conpass);
		
		conpassf=new JPasswordField();
		conpassf.setBounds(220,490,200,25);
		conpassf.setEchoChar('*');
		panel.add(conpassf);
		
		terms=new JRadioButton("I agree with the terms and conditions");
		terms.setBounds(220,525,300,20);
		terms.setFont(myfont);
		terms.setBackground(mycolor);
		panel.add(terms);
		
		reg=new JButton("Registration");
		reg.setBounds(230,555,120,25);
		reg.addMouseListener(this);
		reg.addActionListener(this);
		reg.setBackground(buttoncolor);
		panel.add(reg);
		
		back=new JButton("back");
		back.setBounds(360,555,100,25);
		back.addMouseListener(this);
		back.addActionListener(this);
		back.setBackground(buttoncolor);
		panel.add(back);
		
		logo=new ImageIcon("logopic 3.png");
		logol=new JLabel(logo);
		logol.setBounds(650,450,100,100);
		panel.add(logol);
		
		bg=new ImageIcon("rsz_v870-tang-36.jpg");
		bgl=new JLabel(bg);
		bgl.setBounds(0,0,800,600);
		panel.add(bgl);
		
		this.add(panel);
		
	}
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==reg)
		{
			reg.setBackground(Color.WHITE);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==reg)
		{
			reg.setBackground(buttoncolor);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==back)
		{
			Signup s1=new Signup();
			s1.setVisible(true);
			this.setVisible(false);
		}
		else if(terms.isSelected())
		{
			if(ae.getSource()==reg)
			{
				String name1=namef.getText();
				String email1=emailf.getText();
				String pass1=passf.getText();
				String tradeno=tradef.getText();
				String phone=numberf.getText();
				String address1=addressf.getText();
				AccountPh aph=new AccountPh(name1,email1,tradeno,pass1,phone,address1);
				aph.addpharma();
				if(aph.getaccount(name1,pass1)==true)
				{
					JOptionPane.showMessageDialog(null,"name and pass already taken");
				}
				else
				{
					JOptionPane.showMessageDialog(null,"successfully registered");
					LoginPh logph=new LoginPh();
					logph.setVisible(true);
					this.setVisible(false);
				}
			}
		}
		else if(ae.getSource()!=terms)
		{
			if(ae.getSource()==reg)
			{
				JOptionPane.showMessageDialog(null,"agree with terms and conditions");
			}
		}
		
	}
}