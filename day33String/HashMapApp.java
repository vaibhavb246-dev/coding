package day33String;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class HashMapApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    HashMap hs= new HashMap();
    hs.put(100, 99);
    hs.put(50, 999);
    hs.put(150, 9999);
    hs.put(255, 999999);
    hs.put(75, 9999999);
    hs.put(125, 999999999);
    System.out.println(hs);
    System.out.println("==============");
    
    Set s=hs.keySet();
    Iterator itr=s.iterator();
    while (itr.hasNext())
    {
    	System.out.println(itr.next());
    }
    
    
    Collection c= hs.values();
    
    System.out.println("____________________________________");
    System.out.println("values");
    Iterator itr1= c.iterator();
    while (itr1.hasNext())
    {
    	System.out.println(itr1.next());
    }
    
    
    System.out.println("____________________________________");
    Set s1=hs.entrySet();
    System.out.println("entrySet");
    Iterator itr2=s1.iterator();
    while (itr2.hasNext())
    {
    	System.out.println(itr2.next());
    }
    
	}

}
