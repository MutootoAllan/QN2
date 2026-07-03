public class RiskyExample {
  public static int risky(int value) {
    try {
      System.out.println("Trying with value: " + value);
      int result = 10 / value;
      System.out.println("Result: " + result);
      return result;
    } catch (ArithmeticException e) {
      System.out.println("Caught exception: " + e.getMessage());
      return -1;
    } finally {
      System.out.println("Finally block executed");
    }
  }

  public static void main(String[] args) {
    System.out.println("Calling risky(0)");
    System.out.println("Returned: " + risky(0));
    System.out.println();
    System.out.println("Calling risky(2)");
    System.out.println("Returned: " + risky(2));
  }
}