package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class LoginAs extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel log,bgl,logol;
	JRadioButton doc,patient,admin,pharmasist;
	JButton next,home;
	ImageIcon bg,logo;
	Font myfont;
	Color buttoncolor,mycolor;
	ButtonGroup option;
	public LoginAs()
	{
		super("Login As");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		option=new ButtonGroup();
		myfont=new Font("Times New Roman",Font.PLAIN,20);
		buttoncolor=new Color(152,212,202);
		mycolor=new Color(221,237,234);
		
		log=new JLabel("Login As ");
		log.setBounds(510,55,100,50);
		log.setFont(myfont);
		panel.add(log);
		
		doc=new JRadioButton("Doctor");
		doc.setBounds(500,120,100,50);
		option.add(doc);
		doc.addMouseListener(this);
		doc.addActionListener(this);
		doc.setBackground(mycolor);
		doc.setFont(myfont);
		panel.add(doc);
		
		patient=new JRadioButton("Patient");
		patient.setBounds(500,190,100,50);
		option.add(patient);
		patient.addMouseListener(this);
		patient.addActionListener(this);
		patient.setBackground(mycolor);
		patient.setFont(myfont);
		panel.add(patient);
		
		admin=new JRadioButton("Admin");
		admin.setBounds(500,260,100,50);
		option.add(admin);
		admin.addMouseListener(this);
		admin.addActionListener(this);
		admin.setBackground(mycolor);
		admin.setFont(myfont);
		panel.add(admin);
		
		pharmasist=new JRadioButton("Pharmasist");
		pharmasist.setBounds(500,330,150,50);
		option.add(pharmasist);
		pharmasist.addMouseListener(this);
		pharmasist.addActionListener(this);
		pharmasist.setBackground(mycolor);
		pharmasist.setFont(myfont);
		panel.add(pharmasist);
		
		next=new JButton("Next");
		next.setBounds(500,400,100,30);
		next.addMouseListener(this);
		next.addActionListener(this);
		next.setBackground(buttoncolor);
		panel.add(next);
		
		home=new JButton("Back");
		home.setBounds(610,400,100,30);
		home.addMouseListener(this);
		home.addActionListener(this);
		home.setBackground(buttoncolor);
		panel.add(home);
		
		logo=new ImageIcon("logopic.png");
		logol=new JLabel(logo);
		logol.setBounds(220,170,200,200);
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
		else if(me.getSource()==home)
		{
			home.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==next)
		{
			next.setBackground(buttoncolor);
		}
		else if(me.getSource()==home)
		{
			home.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(doc.isSelected())
		{
			if(ae.getSource()==next)
			{
				Login l1=new Login();
				l1.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(patient.isSelected())
		{
			if(ae.getSource()==next)
			{
				LoginP logp=new LoginP();
				logp.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(admin.isSelected())
		{
			if(ae.getSource()==next)
			{
				LoginA loga=new LoginA();
				loga.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(pharmasist.isSelected())
		{
			if(ae.getSource()==next)
			{
				LoginPh logph=new LoginPh();
				logph.setVisible(true);
				this.setVisible(false);
			}
		}
		if(doc.isSelected())
		{
			if(ae.getSource()==home)
			{
				Login l1=new Login();
				l1.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(patient.isSelected())
		{
			if(ae.getSource()==home)
			{
				LoginP logp=new LoginP();
				logp.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(admin.isSelected())
		{
			if(ae.getSource()==home)
			{
				LoginA loga=new LoginA();
				loga.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(pharmasist.isSelected())
		{
			if(ae.getSource()==home)
			{
				LoginPh logph=new LoginPh();
				logph.setVisible(true);
				this.setVisible(false);
			}
		}
	}
	
}