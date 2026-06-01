public class Fibonacci {
    public static void main(String[] args) {
        int n = 50;
        long firstTerm = 0;
        long secondTerm = 1;

        System.out.println(" Fibonacci numbers:");

        for (int i = 1; i <= n; i++) {
            System.out.print(firstTerm + " ");
            long nextTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = nextTerm;
        }
        System.out.println();
    }
}

