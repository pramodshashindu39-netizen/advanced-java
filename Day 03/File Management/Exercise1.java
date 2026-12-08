import java.io.*;

public class Exercise1{
	public static void main(String args[]){
		File f1=new File("Student.txt");
		System.out.println("f1 : "+f1.exists()); //true
		
		boolean b=f1.renameTo(new File("../Student.txt"));
		System.out.println("Created f1  : "+b); //true
		System.out.println("f1 : "+f1.exists());//false

	}
}
