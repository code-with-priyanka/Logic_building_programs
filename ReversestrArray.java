public class ReversestrArray {
    public static void main(String[] args) {

        String str[] = {"abc", "def", "ghi", "klm"};

        for (int i = str.length - 1; i >= 0; i--) {

            String rev = str[i]; // take one string

            for (int j = rev.length() - 1; j >= 0; j--) {

                System.out.print(rev.charAt(j)); // Fixed here
            }

            System.out.print(","); // new line after each word
        }
    }
}
