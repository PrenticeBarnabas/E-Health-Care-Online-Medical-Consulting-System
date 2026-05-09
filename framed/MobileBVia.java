package framed;
import entity.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class MobileBVia extends JFrame implements MouseListener,ActionListener
{
	private JPanel panel;
	private JLabel select,bgl,logol;
	private JButton bkash,nagad,rocket,upay,back; 
	private Color mycolor,buttoncolor,bc,nc,rc,uc;
	private Font myfont;
	private ImageIcon bg,logo,b,n,u,r;
	public MobileBVia()
	{
		super("Mobile Banking page");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		buttoncolor=new Color(152,212,202);
		bc=new Color(226,90,165);
		rc=new Color(207,106,227);
		uc=new Color(21,166,237);
		nc=new Color(237,102,104);
		mycolor=new Color(221,237,234);
		myfont=new Font("Times New Roman",Font.PLAIN,25);
		
		select=new JLabel("Select Your Payment Methode");
		select.setBounds(230,100,350,35);
		select.setFont(myfont);
		panel.add(select);
		
		b=new ImageIcon("bkash.png");
		n=new ImageIcon("nagad.png");
		u=new ImageIcon("upay.png");
		r=new ImageIcon("rocket.png");
		
		bkash=new JButton(b);
		bkash.setBounds(200,150,200,100);
		bkash.addMouseListener(this);
		bkash.addActionListener(this);
		bkash.setBackground(bc);
		panel.add(bkash);
		
		nagad=new JButton(n);
		nagad.setBounds(420,150,200,100);
		nagad.addMouseListener(this);
		nagad.addActionListener(this);
		nagad.setBackground(nc);
		panel.add(nagad);
	
		rocket=new JButton(r);
		rocket.setBounds(200,270,200,100);
		rocket.addMouseListener(this);
		rocket.addActionListener(this);
		rocket.setBackground(rc);
		panel.add(rocket);
		
		upay=new JButton(u);
		upay.setBounds(420,270,200,100);
		upay.addMouseListener(this);
		upay.addActionListener(this);
		upay.setBackground(uc);
		panel.add(upay);
		

		
		back=new JButton("Back");
		back.setBounds(300,390,140,35);
		back.addMouseListener(this);
		back.addActionListener(this);
		back.setBackground(buttoncolor);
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
		if(me.getSource()==bkash)
		{
			bkash.setBackground(Color.WHITE);
		}
		else if(me.getSource()==nagad)
		{
			nagad.setBackground(Color.WHITE);
		}
		else if(me.getSource()==rocket)
		{
			rocket.setBackground(Color.WHITE);
		}
		else if(me.getSource()==upay)
		{
			upay.setBackground(Color.WHITE);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==bkash)
		{
			bkash.setBackground(bc);
		}
		else if(me.getSource()==nagad)
		{
			nagad.setBackground(nc);
		}
		else if(me.getSource()==rocket)
		{
			rocket.setBackground(rc);
		}
		else if(me.getSource()==upay)
		{
			upay.setBackground(uc);
		}
		
		else if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==back)
		{
			PaymentVia pv1=new PaymentVia();
			pv1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource()==bkash)
		{
		
				Payment p=new Payment();
				p.setVisible(true);
				this.setVisible(false);
		}
		else if(ae.getSource()==nagad)
		{
				Payment p=new Payment();
				p.setVisible(true);
				this.setVisible(false);
		}
		else if(ae.getSource()==rocket)
		{
				Payment p=new Payment();
				p.setVisible(true);
				this.setVisible(false);
	
		}
		else if(ae.getSource()==upay)
		{
				Payment p=new Payment();
				p.setVisible(true);
				this.setVisible(false);
			
		}
	}
}