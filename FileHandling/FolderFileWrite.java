package FileHandling;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class FolderFileWrite {
  public static void main(String [] args){
    try{
      File folder = new File("2ndFolder");
      if(!folder.exists()){
        folder.mkdir();
      }
      File file = new File(folder, "data.txt");
      if(file.createNewFile()){
        System.out.println("file is created");
      }
      else{
        System.out.println("file is already exist");
      }
      FileWriter fw = new FileWriter(file);
      fw.write("hello devraj");
      fw.write("\n you are software engineer\n");
      fw.close();

      

    }catch(IOException e){
      System.out.println("error");
    }

  }
  
}
