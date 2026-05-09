package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class DocProfile extends JFrame implements MouseListener,ActionListener
{
	private JPanel panel;
	private JLabel edit,username,email,chamber,bgl,logol;
	private JTextField usernamef,emailf,chamberf;
	private JButton update,home;
	private ImageIcon bg,logo;
	private Color buttoncolor;
	private Font myfont;
	private String user;
	public void DocProfile(){}
	public DocProfile(String name)
	{
		super("Doctor profile");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		this.user=name;
		
		buttoncolor=new Color(152,212,202);
		myfont=new Font("Times New Roman", Font.PLAIN,20);
		
		edit=new JLabel("Edit Your Profile");
		edit.setBounds(250,100,300,35);
		edit.setFont(myfont);
		panel.add(edit);
		
		username=new JLabel("User Name");
		username.setBounds(220,180,150,35);
		username.setFont(myfont);
		panel.add(username);
		
		usernamef=new JTextField();
		usernamef.setBounds(400,180,150,35);
		panel.add(usernamef);
		
		email=new JLabel("Email");
		email.setBounds(220,260,150,35);
		email.setFont(myfont);
		panel.add(email);
		
		emailf=new JTextField();
		emailf.setBounds(400,260,150,35);
		panel.add(emailf);
		
		chamber=new JLabel("Chamber");
		chamber.setBounds(220,340,150,35);
		chamber.setFont(myfont);
		panel.add(chamber);
		
		chamberf=new JTextField();
		chamberf.setBounds(400,340,150,35);
		panel.add(chamberf);
		
		update=new JButton("Update");
		update.setBounds(250,400,100,35);
		update.setFont(myfont);
		update.setBackground(buttoncolor);
		update.addMouseListener(this);
		update.addActionListener(this);
		panel.add(update);
		
		home=new JButton("Home");
		home.setBounds(370,400,100,35);
		home.setFont(myfont);
		home.setBackground(buttoncolor);
		home.addMouseListener(this);
		home.addActionListener(this);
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
		if(me.getSource()==update)
		{
			update.setBackground(Color.WHITE);
		}
		else if(me.getSource()==home)
		{
			home.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		
		if(me.getSource()==update)
		{
			update.setBackground(buttoncolor);
		}
		else if(me.getSource()==home)
		{
			home.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==update)
		{
			String name1=usernamef.getText();
			String email1=emailf.getText();
			String chamber1=chamberf.getText();
			Accounts acc=new Accounts();
			JOptionPane.showMessageDialog(null,"Info Updated");
			DoctorLogin docl=new DoctorLogin(user);
			docl.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==home)
		{
			DoctorLogin doc=new DoctorLogin(user);
			doc.setVisible(true);
			this.setVisible(false);
		}
	}
	
}