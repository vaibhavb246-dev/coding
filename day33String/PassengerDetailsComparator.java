package day33String;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class PassengerDetailsComparator {


	public static void main(String[] args) {
		Passenger p = new Passenger(1000,"john Deo","Nagpur","Mumbai");
		Passenger p1 = new Passenger(1004,"Devansh","Nagpur","Mumbai");
		Passenger p2 = new Passenger(1002,"goyal","Nagpur","Mumbai");
		Passenger p3 = new Passenger(1003,"nandu","Nagpur","Mumbai");
		ArrayList al= new ArrayList();
		
		al.add(p);
		al.add(p1);
		al.add(p2);
		al.add(p3);
		
		 System.out.println(al);
		 Collections.sort(al);
		 System.out.println(al);

	}

	public Object name;

}
class Passenger implements Comparable
{
	private int P_id;
	private String P_name;
	private String P_city;
	
	public Passenger(int P_id,String P_name,String P_city, String string)
	{
		this.P_id=P_id;
		this.P_name=P_name;
		this.P_city= P_city;
		
	}
	public int getP_id() {
		return P_id;
	}
	
	public String getP_name() {
		return P_name;
	}
	
	public String getP_city() {
		return P_city;
	}
	public String toString(){
		return P_id+" "+P_name+" "+P_city;
	}
	@Override
	public int compare(Object o1,Object o2)
	{
		 int res=(((PassengerDetailsComparator)(o1)).name).compareTo((((PassengerDetails)(o2)).name));
		if(res>0)
		{
			return 1;
			
		}
		else
		{
			return -1;
		}
	}
	
	
}

