public class Code82 {
  public static void main(String[] args) {
    int ages[] = {20, 47, 18, 35, 48, 36, 04, 70};

    float avg, sum = 0;

    int length = ages.length;

    for (int age : ages) {
      sum += age;
    }
    avg = sum / length;
    System.out.println("The average age is: " + avg);
  }
}