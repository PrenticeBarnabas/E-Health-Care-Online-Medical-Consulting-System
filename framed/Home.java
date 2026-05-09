package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Home extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel bgl,logol;
	JRadioButton login,signup;
	ImageIcon bg,logo;
	Color mycolor,buttoncolor;
	JButton next;
	ButtonGroup option;
	Font myfont;
	public Home()
	{
		super("Home");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		option=new ButtonGroup();
		myfont=new Font("",Font.PLAIN,20);
		mycolor=new Color(221,237,234);
		buttoncolor=new Color(152,212,202);
		
		login=new JRadioButton("Login");
		login.setBounds(550,220,100,25);
		option.add(login);
		login.addMouseListener(this);
		login.addActionListener(this);
		login.setFont(myfont);
		login.setBackground(mycolor);
		panel.add(login);
		
		signup=new JRadioButton("Signup");
		signup.setBounds(550,270,100,25);
		option.add(signup);
		signup.addMouseListener(this);
		signup.addActionListener(this);
		signup.setFont(myfont);
		signup.setBackground(mycolor);
		panel.add(signup);
		
		next=new JButton("Next");
		next.setBounds(560,320,85,30);
		next.setBackground(buttoncolor);
		next.addMouseListener(this);
		next.addActionListener(this);
		panel.add(next);
		
		logo=new ImageIcon("logopic.png");
		logol=new JLabel(logo);
		logol.setBounds(250,180,200,200);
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
		if(me.getSource()==next)
		{
			next.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==next)
		{
			next.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(login.isSelected())
		{
			if(ae.getSource()==next)
			{
				LoginAs la1=new LoginAs();
				la1.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(signup.isSelected())
		{
			if(ae.getSource()==next)
			{
				Signup su1=new Signup();
				su1.setVisible(true);
				this.setVisible(false);
			}
		}
		
		
	}
}