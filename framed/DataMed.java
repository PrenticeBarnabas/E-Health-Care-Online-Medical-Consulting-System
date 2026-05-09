package framed;
import java.lang.*;
import java.util.*;
public class DataMed 
{
	private String name,company,quantity,price;
	public static ArrayList<DataMed> medicines=new ArrayList<>();
	public DataMed(){}
	public DataMed(String name,String company,String quantity,String price)
	{
		this.name=name;
		this.company=company;
		this.quantity=quantity;
		this.price=price;
	}
	public void setname(String name)
	{
		this.name=name;
	}
	public void setcompany(String company)
	{
		this.company=company;
	}
	public void setquantity(String quantity)
	{
		this.quantity=quantity;
	}
	public void setprice(String price)
	{
		this.price=price;
	}
	public String getname()
	{
		return name;
	}
	public String getcompany()
	{
		return company;
	}
	public String getquantity()
	{
		return quantity;
	}
	public String getprice()
	{
		return price;
	}
}