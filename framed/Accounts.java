package entity;
import framed.*;
import java.lang.*;
import java.util.*;
import java.io.*;
public class Accounts 
{	private File doc;
	private FileWriter docwriter;
	private String name,reg,email,dep,chamber,quali,special,pass,conpass,user;
	private Scanner sc;
	public Accounts()
	{}
	public Accounts(String user,String chamber,String email,String pass,String name,String dep,String reg,String quali,String special)
	{
		this.user=user;
		this.reg=reg;
		this.email=email;
		this.pass=pass;
		this.dep=dep;
		this.chamber=chamber;
		this.quali=quali;
		this.special=special;
		this.name=name;
	}
	public void setname(String name)
	{
		this.name=name;
	}
	public void setreg(String reg)
	{
		this.reg=reg;
	}
	public void setemail(String email)
	{
		this.email=email;
	}
	public void setpass(String pass)
	{
		this.pass=pass;
	}
	public void setdep(String dep)
	{
		this.dep=dep;
	}
	public void setchamber(String chamber)
	{
		this.chamber=chamber;
	}
	public void setquali(String quali)
	{
		this.quali=quali;
	}
	public void setspecial(String special)
	{
		this.special=special;
	}
	public void setUser(String user)
	{
		this.user=user;
	}
	public String getname()
	{
		return name;
	}
	public String getreg()
	{
		return reg;
	}
	public String getemail()
	{
		return email;
	}
	public String getpass()
	{
		return pass;
	}
	public String getquali()
	{
		return quali;
	}
	public String getchamber()
	{
		return chamber;
	}
	public String getspecial()
	{
		return special;
	}
	public String getdep()
	{
		return dep;
	}
	public String getuser()
	{
		return user;
	}
	public void addDoc()
	{	
		try
		
		{
			doc= new File("./Docdata.txt");
			doc.createNewFile();
			docwriter=new FileWriter(doc,true);
			docwriter.write(getuser()+"\t");
			docwriter.write(getreg()+"\t");
			docwriter.write(getemail()+"\t");
			docwriter.write(getpass()+"\t");
			docwriter.write(getname()+"\t");
			docwriter.write(getdep()+"\t");
			docwriter.write(getquali()+"\t");
			docwriter.write(getspecial()+"\t");
			docwriter.write(getchamber()+"\n");
			docwriter.flush();
			docwriter.close();

		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
	public boolean getAccount(String name,String pass)
	{
		boolean flag=false;
		doc=new File("./Docdata.txt");
		try
		{
			sc=new Scanner(doc);
			while(sc.hasNextLine())
			{
				String line=sc.nextLine();
				String []value=line.split("\t");
				if(value[0].equals(name) && value[3].equals(pass))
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