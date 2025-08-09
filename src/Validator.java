import java.io.File;

public class Validator {

    // Validation: key must be between 1 and 33 inclusive
    public static boolean isValidKey(int key, char[] alphabet) {
        return key >= 1 && key <= 33;
    }

    // Check if the file exists at the given path
    public static boolean isFileExists(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }
}
