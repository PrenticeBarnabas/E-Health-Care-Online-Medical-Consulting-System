package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class DoctorLogin extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel welcome,welcome2,bgl,logol,labell;
	JButton vp,rp,vr,sp,logout,profile;
	Font myfont;
	Color buttoncolor;
	ImageIcon bg,label,logo,picon;
	private String username;
	public DoctorLogin(){}
	public DoctorLogin(String name)
	{
		super("Doctor Page");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		this.username=name;
		
		buttoncolor=new Color(152,212,202);
		myfont=new Font("Times New Roman", Font.PLAIN, 20);
		
		welcome=new JLabel("Welcome Doctor "+username+" To");
		welcome.setBounds(330,340,280,50);
		welcome.setFont(myfont);
		panel.add(welcome);
		
		welcome2=new JLabel("E Health BD");
		welcome2.setBounds(370,370,200,50);
		welcome2.setFont(myfont);
		panel.add(welcome2);
		
		picon=new ImageIcon("profile.png");
		
		profile=new JButton(picon);
		profile.setBounds(0,0,50,50);
		profile.setBackground(buttoncolor);
		profile.addMouseListener(this);
		profile.addActionListener(this);
		panel.add(profile);
		
		vp=new JButton("View Patient");
		vp.setBounds(140,0,130,50);
		vp.addMouseListener(this);
		vp.addActionListener(this);
		vp.setBackground(buttoncolor);
		panel.add(vp);
		
		rp=new JButton("Patient Request");
		rp.setBounds(270,0,130,50);
		rp.addMouseListener(this);
		rp.addActionListener(this);
		rp.setBackground(buttoncolor);
		panel.add(rp);
		
		vr=new JButton("View Reports");
		vr.setBounds(400,0,130,50);
		vr.addMouseListener(this);
		vr.addActionListener(this);
		vr.setBackground(buttoncolor);
		panel.add(vr);
		
		sp=new JButton("Send Prescription");
		sp.setBounds(530,0,150,50);
		sp.addMouseListener(this);
		sp.addActionListener(this);
		sp.setBackground(buttoncolor);
		panel.add(sp);
		
		logout=new JButton("Logout");
		logout.setBounds(680,0,120,50);
		logout.addMouseListener(this);
		logout.addActionListener(this);
		logout.setBackground(buttoncolor);
		panel.add(logout);
		
		label=new ImageIcon("homelabel.png");
		labell=new JLabel(label);
		labell.setBounds(0,0,800,50);
		panel.add(labell);
		
		logo=new ImageIcon("logopic.png");
		logol=new JLabel(logo);
		logol.setBounds(317,150,200,200); 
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
		if(me.getSource()==vp)
		{
			vp.setBackground(Color.WHITE);
		}
		else if(me.getSource()==rp)
		{
			rp.setBackground(Color.WHITE);
		}
		else if(me.getSource()==vr)
		{
			vr.setBackground(Color.WHITE);
		}
		else if(me.getSource()==sp)
		{
			sp.setBackground(Color.WHITE);
		}
		else if(me.getSource()==logout)
		{
			logout.setBackground(Color.WHITE);
		}
		else if(me.getSource()==profile)
		{
			profile.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==vp)
		{
			vp.setBackground(buttoncolor);
		}
		else if(me.getSource()==rp)
		{
			rp.setBackground(buttoncolor);
		}
		else if(me.getSource()==vr)
		{
			vr.setBackground(buttoncolor);
		}
		else if(me.getSource()==sp)
		{
			sp.setBackground(buttoncolor);
		}
		else if(me.getSource()==logout)
		{
			logout.setBackground(buttoncolor);
		}
		else if(me.getSource()==profile)
		{
			profile.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==vp)
		{
			ViewPatient vp1=new ViewPatient(username);
			vp1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==rp)
		{
			PatientReq rp1=new PatientReq(username);
			rp1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==vr)
		{
			ViewReports vr1=new ViewReports(username);
			vr1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==sp)
		{
			SendPresp sp1=new SendPresp(username);
			sp1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==logout)
		{
			Login l1=new Login();
			l1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==profile)
		{
			DocProfile docp=new DocProfile(username);
			docp.setVisible(true);
			this.setVisible(false);
		}
	}
	
	
	}