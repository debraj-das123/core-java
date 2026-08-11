package FileHandling;
import java.io.FileReader;
import java.io.IOException;
public class Read {
  public static void main(String [] args){
    try{
      FileReader reader = new FileReader("text.txt");
      int ch;
      while ((ch = reader.read()) !=-1) {
        System.out.println((char)ch);

        
      }

    }catch(IOException e){
      System.out.println("error" + e.getMessage());
    }
  }
}
