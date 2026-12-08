import java.io.*;
import java.util.*;
class Demo{
	public static void main(String args[])throws IOException{
		//FileReader fr=new FileReader("Demo.java");
		FileInputStream fis=new FileInputStream("Demo.java");
		InputStreamReader isr=new InputStreamReader(fis);
		BufferedReader br=new BufferedReader(isr);
		String line=br.readLine();
		while(line!=null){
			System.out.println(line);
			line=br.readLine();
		}
	}
}
