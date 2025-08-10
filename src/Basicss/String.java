public class Basicss {
    public static void main(String[] args) {
        String input = "hello world";
        char[] chars = input.toCharArray();

        // Find the index of space
        int spaceIndex = -1;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == ' ') {
                spaceIndex = i;
                break;
            }
        }

        // Reverse characters before space
        for (int i = 0, j = spaceIndex - 1; i < j; i++, j--) {
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }

        // Reverse characters after space
        for (int i = spaceIndex + 1, j = chars.length - 1; i < j; i++, j--) {
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }

        // Print the result
        for (char c : chars) {
            System.out.print(c);
        }
        System.out.println(); 
    }
}