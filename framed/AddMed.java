package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class AddMed extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel medlist,bgl,logol,labell,name1,company,quantity,price;
	JTextField namef,companyf,quantityf,pricef;
	JButton vpr,ms,am,mm,logout,home,profile,add;
	Color buttoncolor;
	Font myfont;
	ImageIcon bg,logo,label,picon;
	private String name;
	public AddMed(String name)
	{
		super("Medicine Adding Page");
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

		medlist=new JLabel("Add Medicines");
		medlist.setBounds(300,150,200,50);
		medlist.setFont(myfont);
		panel.add(medlist);
		
		name1=new JLabel("Name");
		name1.setBounds(250,230,100,35);
		name1.setFont(myfont);
		panel.add(name1);
		
		namef=new JTextField();
		namef.setBounds(360,230,150,35);
		panel.add(namef);
		
		company=new JLabel("Company");
		company.setBounds(250,295,100,35);
		company.setFont(myfont);
		panel.add(company);
		
		companyf=new JTextField();
		companyf.setBounds(360,295,150,35);
		panel.add(companyf);
		
		quantity=new JLabel("Quantity");
		quantity.setBounds(250,350,100,35);
		quantity.setFont(myfont);
		panel.add(quantity);
		
		quantityf=new JTextField();
		quantityf.setBounds(360,350,150,35);
		panel.add(quantityf);
		
		price=new JLabel("Price");
		price.setBounds(250,415,100,35);
		price.setFont(myfont);
		panel.add(price);
		
		pricef=new JTextField();
		pricef.setBounds(360,415,150,35);
		panel.add(pricef);
		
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
		
		add=new JButton("Add");
		add.setBounds(300,500,100,35);
		add.addMouseListener(this);
		add.addActionListener(this);
		add.setBackground(buttoncolor);
		panel.add(add);
		
		home=new JButton("Home");
		home.setBounds(420,500,100,35);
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
		else if(me.getSource()==add)
		{
			add.setBackground(Color.WHITE);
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
		else if(me.getSource()==add)
		{
			add.setBackground(buttoncolor);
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
		else if(ae.getSource()==vpr)
		{
			ViewPres vpres=new ViewPres(name);
			vpres.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==ms)
		{
			SentMed smed=new SentMed(name);
			smed.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==mm)
		{
			ManageMed Mmed=new ManageMed(name);
			Mmed.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==profile)
		{
			PharmaPro php=new PharmaPro(name);
			php.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==add)
		{
			String name2=namef.getText();
			String company1=companyf.getText();
			String quantity1=quantityf.getText();
			String price1=pricef.getText();
			DataMed dm=new DataMed(name2,company1,quantity1,price1);
			DataMed.medicines.add(dm);
			if(name2.isEmpty()||company1.isEmpty()||quantity1.isEmpty()||price1.isEmpty())
			{
				JOptionPane.showMessageDialog(null,"fill up the fields");
			}
			else
			{
				JOptionPane.showMessageDialog(null,"medicine added");
			}
		}
	}
}