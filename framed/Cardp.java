package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Cardp extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel pay,cardh,cn,cvv,exdate,bgl,logol;
	JTextField cardhf,cnf,cvvf,exdatef;
	JButton makep,back;
	ImageIcon bg,logo;
	Font myfont;
	Color buttoncolor;
	public Cardp()
	{
		super("Card Payment");
		this.setBounds(200,100,800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		myfont=new Font("Cambria",Font.PLAIN,20);
		buttoncolor=new Color(152,212,202);
		
		pay=new JLabel("Make Your Payment");
		pay.setBounds(300,100,300,30);
		pay.setFont(myfont);
		panel.add(pay);
		
		cardh=new JLabel("Card Holder Name");
		cardh.setBounds(300,150,100,30);
		cardh.setFont(myfont);
		panel.add(cardh);
		
		cardhf=new JTextField();
		cardhf.setBounds(470,150,150,30);
		panel.add(cardhf);
		
		cn=new JLabel("Card Number");
		cn.setBounds(300,200,150,30);
		cn.setFont(myfont);
		panel.add(cn);
		
		cnf=new JTextField();
		cnf.setBounds(470,200,150,30);
		panel.add(cnf);
		
		cvv=new JLabel("CVV");
		cvv.setBounds(300,250,100,30);
		cvv.setFont(myfont);
		panel.add(cvv);
		
		cvvf=new JTextField();
		cvvf.setBounds(470,250,50,30);
		panel.add(cvvf);
		
		exdate=new JLabel("Expiry Date");
		exdate.setBounds(300,300,150,30);
		exdate.setFont(myfont);
		panel.add(exdate);
		
		exdatef=new JTextField();
		exdatef.setBounds(470,350,150,30);
		panel.add(exdatef);
		
		makep=new JButton("Pay");
		makep.setBounds(330,250,100,30);
		makep.setBackground(buttoncolor);
		makep.addMouseListener(this);
		makep.addActionListener(this);
		panel.add(makep);
		
		back=new JButton("Back");
		back.setBounds(450,250,100,30);
		back.setBackground(buttoncolor);
		back.addMouseListener(this);
		back.addActionListener(this);
		panel.add(back);
		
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
		if(me.getSource()==makep)
		{
			makep.setBackground(Color.WHITE);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==makep)
		{
			makep.setBackground(buttoncolor);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		
	}
}