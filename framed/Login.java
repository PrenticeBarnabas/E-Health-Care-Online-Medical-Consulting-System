package framed;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entity.*;
public class Login extends JFrame implements MouseListener,ActionListener
{	JPanel panel;
	JLabel user,pass,imgl,logol;
	JTextField userf;
	JPasswordField passf;
	JButton log,signup;
	ImageIcon background,logo;
	Font namefont;
	Color buttoncolor;
	public Login()
	{
		super("Login");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		namefont=new Font("Cambria", Font.PLAIN, 30);
		buttoncolor=new Color(152,212,202);
		
		
		user=new JLabel("User Name");
		user.setBounds(500,200,100,25);
		panel.add(user);
		
		userf=new JTextField();
		userf.setBounds(500,225,200,25);
		panel.add(userf);
		
		pass=new JLabel("Password");
		pass.setBounds(500,250,100,25);
		panel.add(pass);
		
		passf=new JPasswordField();
		passf.setBounds(500,280,200,25);
		passf.setEchoChar('*');
		panel.add(passf);
		
		log=new JButton("Login");
		log.setBounds(500,350,80,25);
		log.addMouseListener(this);
		log.addActionListener(this);
		log.setBackground(buttoncolor);
		panel.add(log);
		
		signup=new JButton("Signup");
		signup.setBounds(600,350,80,25);
		signup.addMouseListener(this);
		signup.addActionListener(this);
		signup.setBackground(buttoncolor);
		panel.add(signup);
		
		logo=new ImageIcon("logopic.png");
		logol=new JLabel(logo);
		logol.setBounds(220,180,200,200);
		panel.add(logol);
		
		background=new ImageIcon("rsz_v870-tang-36.jpg");
		imgl=new JLabel(background);
		imgl.setBounds(0,0,800,600);
		panel.add(imgl);
		
		
		
		this.add(panel);
	}
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==log)
		{
			log.setBackground(Color.WHITE);
		}
		else if(me.getSource()==signup)
		{
			signup.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==log)
		{
			log.setBackground(buttoncolor);
		}
		else if(me.getSource()==signup)
		{
			signup.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==log)
		{	
			String name=userf.getText();
			String pass=passf.getText();
	
			Accounts acc=new Accounts();
			
			
			if(acc.getAccount(name,pass)==true)
			{
				DoctorLogin doc1=new DoctorLogin(name);
				doc1.setVisible(true);
				this.setVisible(false);
			}
			else 
			{
				JOptionPane.showMessageDialog(null,"account not found");
			}
		}
		else if(ae.getSource()==signup)
		{
			Signup s1=new Signup();
			s1.setVisible(true);
			this.setVisible(false);
		}
	}
	
}