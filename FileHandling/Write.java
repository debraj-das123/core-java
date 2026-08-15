package FileHandling;
import java.io.FileWriter;
import java.io.IOException;
public class Write {
  public static void main(String [] args){
    try{
      FileWriter fw = new FileWriter("text.txt");
      fw.write("hello debraj kamon acho");
      fw.close();
      System.out.println("writen complted");
    }catch(IOException e){
      System.out.println("error");
    }
  }
}
