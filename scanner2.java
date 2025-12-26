import java.util.Scanner;

class Scanner2 {
    public static void main(String[] args) {
        System.out.println("Enter your input:");

        Scanner input = new Scanner(System.in);
        String value = input.nextLine();

        int vowels = 0, consonants = 0, digits = 0;

        for (char c : value.toCharArray()) {
            if (Character.isDigit(c)) {
                digits++;
            } else if (Character.isLetter(c)) {
                char lowerCaseChar = Character.toLowerCase(c);
                if (lowerCaseChar == 'a' || lowerCaseChar == 'e' || lowerCaseChar == 'i' || lowerCaseChar == 'o' || lowerCaseChar == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);

        input.close();
    }
}
