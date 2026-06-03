package Lab4;

public class RecursiveFunctions {

    // factorial
    public int factorial(int n) {

        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // power
    public int calculatePower(int base, int exponent) {

        if (exponent == 0) {
            return 1;
        }

        return base * calculatePower(base, exponent - 1);
    }

    // palindrome wrapper
    public boolean isPalindrome(String word) {

        return isPalindrome(word, 0, word.length() - 1);
    }

    public boolean isPalindrome(String word,
                                int start,
                                int end) {

        if (start >= end) {
            return true;
        }

        if (word.charAt(start) != word.charAt(end)) {
            return false;
        }

        return isPalindrome(word,
                start + 1,
                end - 1);
    }

    // fibonacci wrapper
    public boolean isFibonacci(int numToFind) {

        return isFibonacci(numToFind, 0, 1);
    }

    private boolean isFibonacci(
            int numToFind,
            int a,
            int b) {

        if (a == numToFind) {
            return true;
        }

        if (a > numToFind) {
            return false;
        }

        return isFibonacci(
                numToFind,
                b,
                a + b);
    }

    // Indent-o-tron wrapper
    public void indentotron(int maxNum) {

        indentotron(1, maxNum);
    }

    public void indentotron(
            int currentNum,
            int maxNum) {

        for (int i = 1; i < currentNum; i++) {
            System.out.print("   ");
        }

        System.out.println(
                "This was written by call number "
                        + currentNum + ".");

        if (currentNum < maxNum) {

            indentotron(
                    currentNum + 1,
                    maxNum);
        }

        for (int i = 1; i < currentNum; i++) {
            System.out.print("   ");
        }

        System.out.println(
                "This ALSO written by call number "
                        + currentNum + ".");
    }
}