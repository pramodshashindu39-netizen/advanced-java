import java.io.*;

public class Practise01{
	public static void main(String args[]) {
		
		try{
			Student s1=new Student();
			
			FileOutputStream fos= new FileOutputStream("Student.ser");
			
			ObjectOutputStream oos=new ObjectOutputStream(fos);
			
			oos.writeObject(s1);
			
		}catch(IOException ex){
			System.out.println("Error");
		}
		
	}
}

class Student implements Serializable {
	
	private String name;
	private int age;
	private String city;
	
	public Student(){
		
	}
	
	@Override
	public String toString(){
		return "Student{name : "+name+" age : "+age+" city : "+city+ "}";
	}
}
