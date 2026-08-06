package Day2;

public class UpperCaseCount {
    public static void main(String[] args) {
        String str = "HeLLo";
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                count++;
            }
        }

        System.out.println("Uppercase Letters = " + count);
    }
}