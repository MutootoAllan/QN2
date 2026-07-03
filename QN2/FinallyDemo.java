//PART A
public class FinallyDemo {
  public static int test() {
    try {
      System.out.println("Inside try block");
      return 10;
    } catch (Exception e) {
      System.out.println("Inside catch block");
      return 20;
    } finally {
      System.out.println("Inside finally block");
      return 30;
    }
  }

  public static void main(String[] args) {
    System.out.println("Returned value: " + test());
  }
}