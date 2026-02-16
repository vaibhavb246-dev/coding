package day33String;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class StudentApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Student s= new Student("ankit",21,"male",55,6,'A',90,4,"unmarrid","Nagpur","ankit@gmail.com");
    Student s1= new Student("anuj",22,"male",50,6,'A',96,4,"unmarrid","Nagpur","ankit@gmail.com");
    Student s2= new Student("rahul",20,"male",53,6,'A',92,4,"unmarrid","Nagpur","ankit@gmail.com");
    Student s3= new Student("mohit",23,"male",52,6,'A',91,4,"unmarrid","Nagpur","ankit@gmail.com");
    Student s4= new Student("noor",21,"male",51,6,'A',93,4,"unmarrid","Nagpur","ankit@gmail.com");
    Student s5= new Student("ramesh",20,"male",54,6,'A',94,4,"unmarrid","Nagpur","ankit@gmail.com");
    Student s6= new Student("dolly",19,"male",57,6,'A',96,4,"unmarrid","Nagpur","ankit@gmail.com");
    
    HashMap hs= new HashMap();
    
    
    hs.put(101,s1);
    hs.put(102,s2);
    hs.put(103,s3);
    hs.put(104,s4);
    hs.put(105,s5);
    hs.put(106,s6);
    System.out.println(hs);
    
    LinkedHashMap hs1= new LinkedHashMap()
    
    hs1.put(12,s1);
    hs1.put(13,s2);
    hs1.put(14,s3);
    hs1.put(15,s4);
    hs1.put(16,s5);
    hs1.put(17,s6);
    System.out.println(hs1);
    
    
    
    
    
    
    
    
    
    
//         System.out.println(s.getName());
//         System.out.println(s.getAge());
//         System.out.println(s.getGender());
//         System.out.println(s.getWeight());
//         System.out.println(s.getHeight());
//         System.out.println(s.getBloodgr());
//         System.out.println(s.getMarks());
//         System.out.println(s.getSem());
//         System.out.println(s.getStatus());
//         System.out.println(s.getAddress());
//         System.out.println(s.getEmail());
	}

}
class Student
{
	private String name;
	private int age;
	private String gender;
	private int weight;
	private int height;
	private char bloodgr;
	private int marks;
	private int sem;
	private String status;
	private String address;
	private String email;
	
	
	public Student(String name, int age, String gender, int weight, int height, char bloodgr, int marks, int sem,
			String status, String address, String email) {
		super();
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.weight = weight;
		this.height = height;
		this.bloodgr = bloodgr;
		this.marks = marks;
		this.sem = sem;
		this.status = status;
		this.address = address;
		this.email = email;
	}


	public String getName() {
		return name;
	}


	


	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public int getWeight() {
		return weight;
	}


	public void setWeight(int weight) {
		this.weight = weight;
	}


	public int getHeight() {
		return height;
	}


	public void setHeight(int height) {
		this.height = height;
	}


	public char getBloodgr() {
		return bloodgr;
	}


	public void setBloodgr(char bloodgr) {
		this.bloodgr = bloodgr;
	}


	public int getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}


	public int getSem() {
		return sem;
	}


	public void setSem(int sem) {
		this.sem = sem;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", gender=" + gender + ", weight=" + weight + ", height="
				+ height + ", bloodgr=" + bloodgr + ", marks=" + marks + ", sem=" + sem + ", status=" + status
				+ ", address=" + address + ", email=" + email + "]";
	}
	
	
	
	
	
	
	
	
	
}
