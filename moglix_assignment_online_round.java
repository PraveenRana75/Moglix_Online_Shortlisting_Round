import java.util.Scanner;

public class moglix_assignment_online_round {

    public static int longestValidParentheses(String s) {

        int n = s.length();

        if (n < 2) {
            return 0;
        }

        int[] dp = new int[n];
        int longest = 0;

        for (int i = 1; i < n; i++) {

        
            if (s.charAt(i) != ')') {
                continue;
            }

        

            if (s.charAt(i - 1) == '(') {

                dp[i] = 2;

                if (i >= 2) {
                    dp[i] += dp[i - 2];
                }
            }

        
            else {

                int previousOpen = i - dp[i - 1] - 1;

                if (previousOpen >= 0 && s.charAt(previousOpen) == '(') {

                    dp[i] = dp[i - 1] + 2;

                    if (previousOpen > 0) {
                        dp[i] += dp[previousOpen - 1];
                    }
                }
            }

            if (dp[i] > longest) {
                longest = dp[i];
            }
        }

        return longest;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the parentheses string: ");
        String s = sc.nextLine();

        int answer = longestValidParentheses(s);

        System.out.println("Longest Valid Parentheses Length = " + answer);

        sc.close();
    }
}