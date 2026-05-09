package framed;
import entity.*;;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Payment extends JFrame implements MouseListener,ActionListener
{
	JPanel panel;
	JLabel pay,number,pin,bgl,logol;
	JTextField numberf;
	JPasswordField pinf;
	JButton makep,back;
	ImageIcon bg,logo;
	Font myfont;
	Color buttoncolor;
	public Payment()
	{
		super("Mobile Banking");
		this.setBounds(200,100,800,600);
		panel=new JPanel();
		panel.setLayout(null);
		
		myfont=new Font("Cambria",Font.PLAIN,20);
		buttoncolor=new Color(152,212,202);
		
		pay=new JLabel("Make Your Payment");
		pay.setBounds(300,100,300,30);
		pay.setFont(myfont);
		panel.add(pay);
		
		number=new JLabel("Number");
		number.setBounds(300,150,100,30);
		number.setFont(myfont);
		panel.add(number);
		
		numberf=new JTextField();
		numberf.setBounds(470,150,150,30);
		panel.add(numberf);
		
		pin=new JLabel("Confirm OTP");
		pin.setBounds(300,200,150,30);
		pin.setFont(myfont);
		panel.add(pin);
		
		pinf=new JPasswordField();
		pinf.setBounds(470,200,150,30);
		pinf.setEchoChar('*');
		panel.add(pinf);
		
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
		if(me.getSource()==pay)
		{
			pay.setBackground(Color.WHITE);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(Color.WHITE);
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==pay)
		{
			pay.setBackground(buttoncolor);
		}
		else if(me.getSource()==back)
		{
			back.setBackground(buttoncolor);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==makep)
		{
			String n=numberf.getText();
			String p=pinf.getText();
			if(n.isEmpty()||p.isEmpty())
			{	
				JOptionPane.showMessageDialog(null,"Fill Up Creditials");
			}
			else
			{
				JOptionPane.showMessageDialog(null,"Payment Successful");
			}
		}
		else if(ae.getSource()==back)
		{
			MobileBVia mbv=new MobileBVia();
			mbv.setVisible(true);
			this.setVisible(false);
		}
	}
}