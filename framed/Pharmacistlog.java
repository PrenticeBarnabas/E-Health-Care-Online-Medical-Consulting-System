package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Pharmacistlog extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel welcome,welcome2,bgl,logol,labell;
	JButton vpr,ms,am,mm,logout,profile;
	Color buttoncolor;
	Font myfont;
	ImageIcon bg,logo,label,picon;
	private String user;
	public Pharmacistlog(String user)
	{
		super("Pharmacist Page");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		this.user=user;
		
		myfont=new Font("Times New Roman",Font.PLAIN,20);
		buttoncolor=new Color(152,212,202);
		this.user=user;
		
		picon=new ImageIcon("profile.png");
		
		profile=new JButton(picon);
		profile.setBounds(0,0,50,50);
		profile.setBackground(buttoncolor);
		profile.addMouseListener(this);
		profile.addActionListener(this);
		panel.add(profile);

		welcome=new JLabel("Welcome Pharmacist "+user+" To");
		welcome.setBounds(280,340,350,50);
		welcome.setFont(myfont);
		panel.add(welcome);
		
		welcome2=new JLabel("E Health BD");
		welcome2.setBounds(370,370,200,50);
		welcome2.setFont(myfont);
		panel.add(welcome2);
		
		vpr=new JButton("View Prescription");
		vpr.setBounds(140,0,150,50);
		vpr.addMouseListener(this);
		vpr.addActionListener(this);
		vpr.setBackground(buttoncolor);
		panel.add(vpr);
		
		ms=new JButton("Medicine Sent");
		ms.setBounds(290,0,130,50);
		ms.addMouseListener(this);
		ms.addActionListener(this);
		ms.setBackground(buttoncolor);
		panel.add(ms);
		
		am=new JButton("Add Medicine");
		am.setBounds(420,0,130,50);
		am.addMouseListener(this);
		am.addActionListener(this);
		am.setBackground(buttoncolor);
		panel.add(am);
		
		mm=new JButton("Manage Medicine");
		mm.setBounds(550,0,150,50);
		mm.addMouseListener(this);
		mm.addActionListener(this);
		mm.setBackground(buttoncolor);
		panel.add(mm);
		
		logout=new JButton("Logout");
		logout.setBounds(700,0,100,50);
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
		if(me.getSource()==vpr)
		{
			vpr.setBackground(Color.WHITE);
		}
		else if(me.getSource()==ms)
		{
			ms.setBackground(Color.WHITE);
		}
		else if(me.getSource()==am)
		{
			am.setBackground(Color.WHITE);
		}
		else if(me.getSource()==mm)
		{
			mm.setBackground(Color.WHITE);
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
		if(me.getSource()==vpr)
		{
			vpr.setBackground(buttoncolor);
		}
		else if(me.getSource()==ms)
		{
			ms.setBackground(buttoncolor);
		}
		else if(me.getSource()==am)
		{
			am.setBackground(buttoncolor);
		}
		else if(me.getSource()==mm)
		{
			mm.setBackground(buttoncolor);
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
		if(ae.getSource()==logout)
		{
			LoginPh logph=new LoginPh();
			logph.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==vpr)
		{
			ViewPres vpres=new ViewPres(user);
			vpres.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==ms)
		{
			SentMed sentmed=new SentMed(user);
			sentmed.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==am)
		{
			AddMed addmed=new AddMed(user);
			addmed.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==mm)
		{
			ManageMed Mmed=new ManageMed(user);
			Mmed.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==profile)
		{
			PharmaPro php=new PharmaPro(user);
			php.setVisible(true);
			this.setVisible(false);
		}
	}
}