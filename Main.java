package Abstract;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        TestCase[] tests = new TestCase[n];
        for (int i = 0; i < tests.length; i++){
            String type = input.next();

            String id = input.next();

            int duration = input.nextInt();

            int result = input.nextInt();

            if (type.equals("API")){
                tests[i] = new ApiTest(id, duration, result);
            }else {
                tests[i] = new UiTest(id, duration, result);
            }
        }
        int passedTests = 0;
        int failedTests = 0;
        int totalDuration = 0;

        for (int i = 0; i < tests.length; i++) {
            System.out.println(tests[i].formatLine());
            if (tests[i].isPassed()) {
                passedTests++;
            }else {
                failedTests++;
            }
            totalDuration = totalDuration + tests[i].getDuration();
        }
        System.out.println("PASSED: " + passedTests);
        System.out.println("FAILED: " + failedTests);
        System.out.println("TOTAL_DURATION: " + totalDuration);
    }
}
