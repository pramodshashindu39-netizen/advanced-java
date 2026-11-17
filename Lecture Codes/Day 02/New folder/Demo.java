import java.io.*;

public class Demo{
	public static void main(String args []){
		File folder  = new File("MyTestFolder");
		File file = new File("MyTestFolder/sample.txt");
		folder.mkdir();
		try{
			file.createNewFile();
		}catch(IOException e){
			System.out.println(e);
		}
		
		File renamedFile = new File("MyTestFolder/sample2.txt");
		file.renameTo(renamedFile);
	}
}
