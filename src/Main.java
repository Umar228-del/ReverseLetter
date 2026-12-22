public class Main {
    public static void main(String[] args) {

        String name = "J@va the be$t!123";
        char[] chars = name.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {

            if (!Character.isLetter(chars[left])) {
                left++;
            } else if (!Character.isLetter(chars[right])) {
                right--;

            } else {
                char temp = chars[right];
                chars[right] = chars[left];
                chars[left] = temp;

                left++;
                right--;

            }

        }

        System.out.println(chars);
    }
}