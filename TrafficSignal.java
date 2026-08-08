import java.util.Scanner;

public class TrafficSignal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter signal log: ");
        String log = sc.nextLine();

        char maxChar = log.charAt(0);
        int maxCount = 1;

        int count = 1;

        for(int i = 1; i < log.length(); i++) {

            if(log.charAt(i) == log.charAt(i - 1)) {
                count++;
            } else {
                count = 1;
            }

            if(count > maxCount) {
                maxCount = count;
                maxChar = log.charAt(i);
            }
        }

        System.out.println("Longest Streak: '" + maxChar +
                           "' repeated " + maxCount + " times");

        sc.close();
    }
}
