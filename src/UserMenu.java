import java.io.IOException;
import java.util.Scanner;

public class UserMenu {

    public static void printMenu() {
        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager();
        Validator validator = new Validator();

        System.out.println("\nSelect mode:\n");
        System.out.println("Encryption – 1 + Enter");
        System.out.println("Decryption – 2 + Enter");
        System.out.println("Exit – 0 + Enter");

        int button = scanner.nextInt();
        scanner.nextLine();

        switch (button) {
            case 1 -> encryptFile(scanner, fileManager, validator);
            case 2 -> decryptFile(scanner, fileManager, validator);
            case 0 -> exitProgram();
            default -> System.out.println("Invalid command.");
        }

        scanner.close();
    }

    private static void encryptFile(Scanner scanner, FileManager fileManager, Validator validator) {
        System.out.print("Enter the path to the file for reading: ");
        String inputPath = scanner.nextLine();

        if (!validator.isFileExists(inputPath)) {
            System.out.println("File not found: " + inputPath);
            return;
        }

        String content = fileManager.readFile(inputPath);

        System.out.print("Enter the path to the file for writing: ");
        String outputPath = scanner.nextLine();

        System.out.print("Enter the key (1–33): ");
        int key = scanner.nextInt();
        scanner.nextLine();

        if (!validator.isValidKey(key, null)) {
            System.out.println("Invalid key. Allowed range: 1–33");
            return;
        }

        String encrypted = CaesarCipher.encrypt(content, key);
        fileManager.writeFile(encrypted, outputPath);
        System.out.println("Text encrypted.");
    }

    private static void decryptFile(Scanner scanner, FileManager fileManager, Validator validator) {
        System.out.print("Enter the path to the file for decryption: ");
        String inputPath = scanner.nextLine();

        if (!validator.isFileExists(inputPath)) {
            System.out.println("File not found: " + inputPath);
            return;
        }

        System.out.print("Enter the path to the file for writing: ");
        String outputPath = scanner.nextLine();

        System.out.print("Enter the key (1–33): ");
        int key = scanner.nextInt();
        scanner.nextLine();

        if (!validator.isValidKey(key, null)) {
            System.out.println("Invalid key. Allowed range: 1–33");
            return;
        }

        String content = fileManager.readFile(inputPath);
        String decrypted = CaesarCipher.decrypt(content, key);
        fileManager.writeFile(decrypted, outputPath);
        System.out.println("Text decrypted.");
    }

    private static void exitProgram() {
        System.out.println("Exiting the program.");
    }
}
