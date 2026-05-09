package framed;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class PaymentVia extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel payment,bgl,logol;
	JRadioButton card,mobileb;
	ButtonGroup option;
	JButton next,back;
	Color mycolor,buttoncolor;
	Font myfont;
	ImageIcon bg,logo;
	public PaymentVia()
	{
		super("Payment Page");
		this.setSize(800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		buttoncolor=new Color(152,212,202);
		mycolor=new Color(221,237,234);
		myfont=new Font("Times New Roman",Font.PLAIN,20);
		option=new ButtonGroup();
		
		payment=new JLabel("Select Payment Option");
		payment.setBounds(400,150,200,35);
		payment.setFont(myfont);
		panel.add(payment);
		
		card=new JRadioButton("Card");
		card.setBounds(400,200,100,35);
		card.addMouseListener(this);
		card.addActionListener(this);
		option.add(card);
		card.setFont(myfont);
		card.setBackground(mycolor);
		panel.add(card);
		
		mobileb=new JRadioButton("Mobile Banking");
		mobileb.setBounds(400,250,200,35);
		mobileb.addMouseListener(this);
		mobileb.addActionListener(this);
		option.add(mobileb);
		mobileb.setFont(myfont);
		mobileb.setBackground(mycolor);
		panel.add(mobileb);
		
		
		next=new JButton("Next");
		next.setBounds(400,300,100,25);
		next.addMouseListener(this);
		next.addActionListener(this);
		next.setBackground(buttoncolor);
		panel.add(next);
		
		back=new JButton("Back");
		back.setBounds(510,300,100,25);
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
		if(me.getSource()==next)
		{
			next.setBackground(buttoncolor);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(mobileb.isSelected())
		{
			if(ae.getSource()==next)
			{
				MobileBVia mbv1=new MobileBVia();
				mbv1.setVisible(true);
				this.setVisible(false);
			}
		}
			
		else if(card.isSelected())
		{
			if(ae.getSource()==next)
			{
				Cardp cp=new Cardp();
				cp.setVisible(true);
				this.setVisible(false);
			}
		}
		if(mobileb.isSelected())
		{
			if(ae.getSource()==back)
			{
				
			}
		}
			
		else if(card.isSelected())
		{
			if(ae.getSource()==back)
			{
				
			}
		}
	}
}