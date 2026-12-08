import java.io.*;
import java.util.*;
class Exercise1{
	public static void main(String args[])throws IOException{
		//FileReader fr=new FileReader("Demo.java");
		
		//FileInputStream fis=new FileInputStream(System.in);
		
		//String ar = System.in.read();
		
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		String line=br.readLine();
		while(line!=null){
			System.out.println(line);
			line=br.readLine();
		}
	}
}
