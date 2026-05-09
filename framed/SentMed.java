package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.*;
public class SentMed extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel medlist,bgl,logol,labell,ehealth;
	JButton vpr,ms,am,mm,logout,home,profile;
	Color buttoncolor;
	Font myfont;
	ImageIcon bg,logo,label,picon;
	JTable table;
	DefaultTableModel model;
	JScrollPane scroll;
	private String name;
	public SentMed(String name)
	{
		super("Medicine Sent Page");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		this.name=name;
		
		myfont=new Font("Times New Roman",Font.PLAIN,20);
		buttoncolor=new Color(152,212,202);
		
		picon=new ImageIcon("profile.png");
		
		profile=new JButton(picon);
		profile.setBounds(0,0,50,50);
		profile.setBackground(buttoncolor);
		profile.addMouseListener(this);
		profile.addActionListener(this);
		panel.add(profile);

		medlist=new JLabel("Medicine Sent");
		medlist.setBounds(300,100,200,35);
		medlist.setFont(myfont);
		panel.add(medlist);
		
		createtable();
		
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
		logout.setBounds(699,0,100,50);
		logout.addMouseListener(this);
		logout.addActionListener(this);
		logout.setBackground(buttoncolor);
		panel.add(logout);
		
		home=new JButton("Home");
		home.setBounds(350,450,100,35);
		home.addMouseListener(this);
		home.addActionListener(this);
		home.setBackground(buttoncolor);
		panel.add(home);
		
		label=new ImageIcon("homelabel.png");
		labell=new JLabel(label);
		labell.setBounds(0,0,800,50);
		panel.add(labell);
		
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
		model.addColumn("PRESCRIPTION");
		
		table = new JTable(model);
		table.setBounds(0, 0, 400, 200);
		table.setRowHeight(30);
		table.setBackground(new Color(121,228,230));
		table.setSelectionBackground(new Color(255, 153, 51));
		
		
		scroll = new JScrollPane(table);
		scroll.setBounds(100,150,600,200);
		panel.add(scroll);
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
		else if(me.getSource()==home)
		{
			home.setBackground(Color.WHITE);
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
		else if(me.getSource()==home)
		{
			home.setBackground(buttoncolor);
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
		else if(ae.getSource()==home)
		{
			Pharmacistlog phl=new Pharmacistlog(name);
			phl.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==am)
		{
			AddMed addmed=new AddMed(name);
			addmed.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==mm)
		{
			ManageMed Mmed=new ManageMed(name);
			Mmed.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==vpr)
		{
			ViewPres vpres=new ViewPres(name);
			vpres.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==profile)
		{
			PharmaPro php=new PharmaPro(name);
			php.setVisible(true);
			this.setVisible(false);
		}
	}
}