package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.*;
public class PatientReq extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel heading,ehealth,bgl,logol,labell;
	JButton home,vp,rp,vr,sp,logout,accept,profile;
	ImageIcon bg,logo,label,picon;
	Color buttoncolor;
	Font myfont;
	JTable table;
	DefaultTableModel model;
	JScrollPane scroll;
	private String user;
	public PatientReq(){}
	public PatientReq(String name)
	{
		super("View Patient Request");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		this.user=name;
		
		myfont=new Font("Cambria",Font.PLAIN,20);
		buttoncolor=new Color(152,212,202);
		
		heading=new JLabel("Patient Request List");
		heading.setFont(myfont);
		heading.setBounds(300,100,200,50);
		panel.add(heading);
		
		createtable();
		
		picon=new ImageIcon("profile.png");
		
		profile=new JButton(picon);
		profile.setBounds(0,0,50,50);
		profile.setBackground(buttoncolor);
		profile.addMouseListener(this);
		profile.addActionListener(this);
		panel.add(profile);
		
		vp=new JButton("View Patient");
		vp.addMouseListener(this);
		vp.addActionListener(this);
		vp.setBounds(140,0,130,50);
		vp.setBackground(buttoncolor);
		panel.add(vp);
		
		rp=new JButton("Patient Request");
		rp.addMouseListener(this);
		rp.addActionListener(this);
		rp.setBounds(270,0,130,50);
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
		
		
		home=new JButton("Home");
		home.setBounds(410,400,100,35);
		home.addMouseListener(this);
		home.addActionListener(this);
		home.setBackground(buttoncolor);
		panel.add(home);
		
		accept=new JButton("Accept");
		accept.setBounds(290,400,100,35);
		accept.addMouseListener(this);
		accept.addActionListener(this);
		accept.setBackground(buttoncolor);
		panel.add(accept);
		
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
	public void createtable()
	{
		
		model = new DefaultTableModel();
		model.addColumn("NAME");
		model.addColumn("EMAIL");
		model.addColumn("PHONE");
		model.addColumn("GENDER");
		model.addColumn("BLOOD");
		model.addColumn("PROBLEM");
		model.addColumn("DATE");
		
		
		table = new JTable(model);
		table.setBounds(0, 0, 400, 200);
		table.setRowHeight(30);
		table.setBackground(new Color(121,228,230));
		table.setSelectionBackground(new Color(255, 153, 51));
		
		
		scroll = new JScrollPane(table);
		scroll.setBounds(25,150,750,200);
		panel.add(scroll);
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
		else if(me.getSource()==home)
		{
			home.setBackground(Color.WHITE);
		}
		else if(me.getSource()==accept)
		{
			accept.setBackground(Color.WHITE);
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
		else if(me.getSource()==home)
		{
			home.setBackground(buttoncolor);
		}
		else if(me.getSource()==accept)
		{
			accept.setBackground(buttoncolor);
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
			ViewPatient vp1=new ViewPatient (user);
			vp1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==vr)
		{
			ViewReports vr1=new ViewReports(user);
			vr1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==sp)
		{
			SendPresp sp1=new SendPresp(user);
			sp1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==logout)
		{
			Login l1=new Login();
			l1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==home)
		{
			DoctorLogin doc=new DoctorLogin(user);
			doc.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==accept)
		{
			JOptionPane.showMessageDialog(null,"Patient Accepted");
		}
		else if(ae.getSource()==profile)
		{
			DocProfile docp=new DocProfile(user);
			docp.setVisible(true);
			this.setVisible(false);
		}
	}
}
