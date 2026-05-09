package entity;
import framed.*;
import java.lang.*;
import java.io.*;
import java.util.*;
public class AccountPh
{
	private File Pharma;
	private FileWriter Pharmaw;
	private String name,email,phone,tradeno,address,pass;
	private Scanner sc;
	public AccountPh(){}
	public AccountPh(String name,String email,String tradeno,String pass,String phone,String address)
	{
		this.name=name;
		this.email=email;
		this.phone=phone;
		this.tradeno=tradeno;
		this.pass=pass;
		this.address=address;
	}
	public void setname(String name)
	{
		this.name=name;
	}
	public void setemail(String email)
	{
		this.email=email;
	}
	public void settradeno(String tradeno)
	{
		this.tradeno=tradeno;
	}
	public void setpass(String pass)
	{
		this.pass=pass;
	}
	public void setphone(String phone)
	{
		this.phone=phone;
	}
	public void setaddress(String address)
	{
		this.address=address;
	}
	public String getname()
	{
		return name;
	}
	public String getemail()
	{
		return email;
	}
	public String getphone()
	{
		return phone;
	}
	public String getpass()
	{
		return pass;
	}
	public String gettradeno()
	{
		return tradeno;
	}
	public String getaddress()
	{
		return address;
	}
	public void addpharma()
	{
		try
		{
			Pharma=new File("./Pharmadata.txt");
			Pharma.createNewFile();
			Pharmaw=new FileWriter(Pharma,true);
			Pharmaw.write(getname()+"\t");
			Pharmaw.write(getphone()+"\t");
			Pharmaw.write(getemail()+"\t");
			Pharmaw.write(getpass()+"\t");
			Pharmaw.write(gettradeno()+"\t");
			Pharmaw.write(getaddress()+"\n");
			Pharmaw.flush();
			Pharmaw.close();
			
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
	public boolean getaccount(String name,String pass)
	{
		boolean flag=false;
		Pharma=new File("./Pharmadata.txt");
		try
		{
			sc=new Scanner(Pharma);
			while(sc.hasNextLine())
			{
				String line=sc.nextLine();
				String[] value=line.split("\t");
				if(value[0].equals(name)&&value[3].equals(pass))
				{
					flag=true;
				}
			}
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
		return flag;
	}
}