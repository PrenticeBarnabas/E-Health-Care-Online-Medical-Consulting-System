package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class SendPresp extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel name,id,problem,prep,instruction,heading,bgl,labell,logol,ehealth;
	JTextField namef,idf,problemf,prepf,instructionf;
	JButton upload,reset,home,vp,rp,vr,sp,logout,profile;
	Color buttoncolor;
	Font myfont;
	ImageIcon bg,label,logo,picon;
	private String user;
	public SendPresp(){}
	public SendPresp(String user)
	{
		super("Send Prescription");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		this.user=user;
		
		buttoncolor=new Color(152,212,202);
		myfont=new Font("Times New Roman", Font.PLAIN,20);
		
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
		
		heading=new JLabel("Send Prescription To Patient");
		heading.setBounds(230,100,250,50);
		heading.setFont(myfont);
		panel.add(heading);
		
		name=new JLabel("Name");
		name.setBounds(230,170,100,50);
		name.setFont(myfont);
		panel.add(name);
		
		namef=new JTextField();
		namef.setBounds(390,170,200,35);
		panel.add(namef);
		
		id=new JLabel("ID");
		id.setBounds(230,230,100,50);
		id.setFont(myfont);
		panel.add(id);
		
		idf=new JTextField();
		idf.setBounds(390,230,200,35);
		panel.add(idf);
		
		problem=new JLabel("Problem");
		problem.setBounds(230,290,100,50);
		problem.setFont(myfont);
		panel.add(problem);
		
		problemf=new JTextField();
		problemf.setBounds(390,290,200,35);
		panel.add(problemf);
		
		prep=new JLabel("Prepscription");
		prep.setBounds(230,350,150,50);
		prep.setFont(myfont);
		panel.add(prep);
		
		prepf=new JTextField();
		prepf.setBounds(390,350,200,35);
		panel.add(prepf);
		
		instruction=new JLabel("Instruction");
		instruction.setBounds(230,410,150,50);
		instruction.setFont(myfont);
		panel.add(instruction);
		
		instructionf=new JTextField();
		instructionf.setBounds(390,410,200,35);
		panel.add(instructionf);
		
		upload=new JButton("Upload");
		upload.addMouseListener(this);
		upload.addActionListener(this);
		upload.setBounds(230,470,100,50);
		upload.setBackground(buttoncolor);
		panel.add(upload);
		
		reset=new JButton("Reset");
		reset.setBounds(340,470,100,50);
		reset.addMouseListener(this);
		reset.addActionListener(this);
		reset.setBackground(buttoncolor);
		panel.add(reset);
		
		home=new JButton("Home");
		home.setBounds(450,470,100,50);
		home.addMouseListener(this);
		home.addActionListener(this);
		home.setBackground(buttoncolor);
		panel.add(home);
		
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
		else if(me.getSource()==upload)
		{
			upload.setBackground(Color.WHITE);
		}
		else if(me.getSource()==reset)
		{
			reset.setBackground(Color.WHITE);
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
		else if(me.getSource()==upload)
		{
			upload.setBackground(buttoncolor);
		}
		else if(me.getSource()==reset)
		{
			reset.setBackground(buttoncolor);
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
		if(ae.getSource()==vp)
		{
			ViewPatient vp1=new ViewPatient(user);
			vp1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==rp)
		{
			PatientReq pr=new PatientReq(user);
			pr.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==vr)
		{
			ViewReports vr1=new ViewReports(user);
			vr1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==upload)
		{
			JOptionPane.showMessageDialog(null,"Prescription Uploaded Successfully");
			DoctorLogin dl1=new DoctorLogin(user);
			dl1.setVisible(true);
			this.setVisible(false);
			
		}
		else if(ae.getSource()==reset)
		{
			SendPresp sp1=new SendPresp(user);
			sp1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==home)
		{
			DoctorLogin dl2=new DoctorLogin(user);
			dl2.setVisible(true);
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
			DocProfile docp=new DocProfile(user);
			docp.setVisible(true);
			this.setVisible(false);
		}
	}
}