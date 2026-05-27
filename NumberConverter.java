import java.util.Scanner;

public class NumberConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Number Converter");
        System.out.println("1. Binary to Decimal");
        System.out.println("2. Decimal to Binary");
        System.out.println("3. Hexadecimal to Decimal");
        System.out.println("4. Decimal to Hexadecimal");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline left-over

        switch (choice) {
            case 1:
                System.out.print("Enter binary number: ");
                String binary = scanner.nextLine();
                System.out.println("Decimal: " + binaryToDecimal(binary));
                break;
            case 2:
                System.out.print("Enter decimal number: ");
                int decimal = scanner.nextInt();
                System.out.println("Binary: " + decimalToBinary(decimal));
                break;
            case 3:
                System.out.print("Enter hexadecimal number: ");
                String hex = scanner.nextLine();
                System.out.println("Decimal: " + hexToDecimal(hex));
                break;
            case 4:
                System.out.print("Enter decimal number: ");
                int decimal2 = scanner.nextInt();
                System.out.println("Hexadecimal: " + decimalToHex(decimal2));
                break;
            default:
                System.out.println("Invalid choice");
        }
    }

    public static int binaryToDecimal(String binary) {
        return Integer.parseInt(binary, 2);
    }

    public static String decimalToBinary(int decimal) {
        return Integer.toBinaryString(decimal);
    }

    public static int hexToDecimal(String hex) {
        return Integer.parseInt(hex, 16);
    }

    public static String decimalToHex(int decimal) {
        return Integer.toHexString(decimal);
    }
}
