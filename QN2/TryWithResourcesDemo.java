import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesDemo {
  public static void main(String[] args) {

    try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
      String line = reader.readLine();
      while (line != null) {
        System.out.println(line);
        line = reader.readLine();
      }
    } catch (IOException e) {
      System.out.println("Error reading file: " + e.getMessage());
    }
    System.out.println("File was automatically closed!");
  }
}