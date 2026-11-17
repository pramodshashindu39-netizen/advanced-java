import java.io.File;

public class FolderCreate{
	public static void main(String arge[]){
		File folder=new File("FolderCreatePractice");
		folder.mkdir();
		
		File folder2=new File("FolderCreatePractice2"); // Differnt objcets but same folder name and only create one folder ? 
		folder2.mkdir();

	}
}
