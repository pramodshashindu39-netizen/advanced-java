import java.io.*;

class Practise02{
	public static void main (String args[]) throws IOException,ClassNotFoundException{
		FileInputStream fis= new FileInputStream("Student.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Student c1 = (Student)ois.readObject();
		
		System.out.println(c1);
	}	
}
