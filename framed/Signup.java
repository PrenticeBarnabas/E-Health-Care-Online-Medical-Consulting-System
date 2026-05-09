package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Signup extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel signup,imgl,labell;
	JRadioButton doc,patient,pharma,admin;
	ButtonGroup signupoption;
	JButton next,back;
	ImageIcon background,label;
	Font myfont,myfont1;
	Color mycolor,buttoncolor;
	int flag=0;
	public Signup()
	{
		super("Sign up");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		mycolor=new Color(221,237,234);
		buttoncolor=new Color(152,212,202);
		myfont=new Font("Times New Roman", Font.PLAIN, 30);
		myfont1=new Font("Times New Roman",Font.PLAIN,25);
		
		signup=new JLabel("Select Signup As a,");
		signup.setBounds(400,100,300,50);
		signup.setFont(myfont);
		panel.add(signup);
		
		signupoption=new ButtonGroup();
		
		doc=new JRadioButton("Doctor");
		doc.setBounds(400,175,150,25);
		signupoption.add(doc);
		doc.addMouseListener(this);
		doc.addActionListener(this);
		doc.setFont(myfont1);
		doc.setBackground(mycolor);
		doc.setOpaque(true);
		panel.add(doc);
		
		patient=new JRadioButton("Patient");
		patient.setBounds(400,225,150,25);
		signupoption.add(patient);
		patient.addMouseListener(this);
		patient.addActionListener(this);
		patient.setFont(myfont1);
		patient.setBackground(mycolor);
		panel.add(patient);
		
		pharma=new JRadioButton("Pharmasist");
		pharma.setBounds(400,275,200,25);
		signupoption.add(pharma);
		patient.addMouseListener(this);
		patient.addActionListener(this);
		pharma.setFont(myfont1);
		pharma.setBackground(mycolor);
		panel.add(pharma);
		
		admin=new JRadioButton("Admin");
		admin.setBounds(400,325,150,25);
		signupoption.add(admin);
		admin.addMouseListener(this);
		admin.addActionListener(this);
		admin.setFont(myfont1);
		admin.setBackground(mycolor);
		panel.add(admin);
		
		next=new JButton("Next");
		next.setBounds(400,375,100,30);
		next.setBackground(buttoncolor);
		next.addMouseListener(this);
		next.addActionListener(this);
		panel.add(next);
		
		back=new JButton("Back");
		back.setBounds(520,375,100,30);
		back.setBackground(buttoncolor);
		back.addMouseListener(this);
		back.addActionListener(this);
		panel.add(back);
		
		label=new ImageIcon("logopic 3.png");
		labell=new JLabel(label);
		labell.setBounds(650,450,100,100);
		panel.add(labell);
		
		background=new ImageIcon("rsz_v870-tang-36.jpg");
		imgl=new JLabel(background);
		imgl.setBounds(0,0,800,600);
		panel.add(imgl);
		
		setVisible(true);
		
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
		if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
		else if(me.getSource()==next)
		{
			next.setBackground(buttoncolor);
		}
		
	}
	public void actionPerformed(ActionEvent ae)
	{
		
		if(doc.isSelected())
		{	if(ae.getSource()==next)
			{DoctorSignup ds1=new DoctorSignup();
				ds1.setVisible(true);
				this.setVisible(false);
			}
			else if(ae.getSource()==back)
			{
				Home h1=new Home();
				h1.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(ae.getSource()==back)
		{
				Home h1=new Home();
				h1.setVisible(true);
				this.setVisible(false);
		}
		else if(patient.isSelected())
		{
			if(ae.getSource()==next)
			{
				FramePatientSignup ps=new FramePatientSignup();
				ps.setVisible(true);
				this.setVisible(false);
			}
		}
		else if(pharma.isSelected())
		{
			if(ae.getSource()==next)
			{
				PharmacistSignup signph=new PharmacistSignup();
				signph.setVisible(true);
				this.setVisible(false);
			}
		}
		
		
	}
	
}