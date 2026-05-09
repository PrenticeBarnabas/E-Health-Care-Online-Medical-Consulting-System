package entity;
import framed.*;
import java.lang.*;
import java.util.*;
import java.io.*;
public class AccountP 
{
	private File patient;
	private FileWriter patientwriter;
	private String user,number,email,pass,conpass,gender,blood,name;
	private Scanner sc;
	public AccountP(){}
	public AccountP(String user,String number,String email,String pass, String conpass,String gender,String blood,String name)
	{
		this.user=user;
		this.number=number;
		this.email=email;
		this.pass=pass;
		this.conpass=conpass;
		this.gender=gender;
		this.blood=blood;
		this.name=name;
	}
	public void setuser(String user)
	{
		
		this.user=user;
	}
	public void setname(String name)
	{
		this.name=name;
	}
	public void setnumber(String number)
	{
		this.number=number;
	}
	public void setemail(String email)
	{
		this.email=email;
	}
	public void setpass(String pass)
	{
		this.pass=pass;
	}
	public void setconpass(String conpass)
	{
		this.conpass=conpass;
	}
	public void setgender(String gender)
	{
		this.gender=gender;
	}
	public void setblood(String blood)
	{
		this.blood=blood;
	}
	public String getuser()
	{
		return user;
	}
	public String getnumber()
	{
		return number;
	}
	public String getemail()
	{
		return email;
	}
	public String getpass()
	{
		return pass;
	}
	public String getconpass()
	{
		return conpass;
	}
	public String getgender()
	{
		return gender;
	}
	public String getblood()
	{
		return blood;
	}
	public String getname()
	{
		return name;
	}
	public void addpatient()
	{
		try
		{
			patient=new File("./Patient.txt");
			patient.createNewFile();
			patientwriter=new FileWriter(patient,true);
			patientwriter.write(getuser()+"\t");
			patientwriter.write(getnumber()+"\t");
			patientwriter.write(getemail()+"\t");
			patientwriter.write(getpass()+"\t");
			patientwriter.write(getname()+"\t");
			patientwriter.write(getgender()+"\t");
			patientwriter.write(getblood()+"\n");
			patientwriter.flush();
			patientwriter.close();
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
	public boolean getaccount(String name,String pass)
	{
		boolean flag=false;
		patient=new File("./Patient.txt");
		try
		{
			sc=new Scanner(patient);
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