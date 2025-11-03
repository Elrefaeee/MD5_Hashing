import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;

public class HashFunctionExample {

    public static void main(String[] args) {
        try {
            // Step 1: Create a text file
            String originalFileName = "original.txt";
            createTextFile(originalFileName, "This is the original content.");

            // Step 2: Generate H1 for the original file
            String h1 = generateHash(originalFileName, "MD5");
            System.out.println("H1 (MD5): " + h1);

            // Step 3: Flip one bit in the input file
            flipOneBit(originalFileName);

            // Step 4: Generate H2 for the modified file
            String h2 = generateHash(originalFileName, "MD5");
            System.out.println("H2 (MD5): " + h2);

            // Compare H1 and H2
            if (h1.equals(h2)) {
                System.out.println("H1 and H2 are the same.");
            } else {
                System.out.println("H1 and H2 are different.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Function to create a text file
    private static void createTextFile(String fileName, String content) throws IOException {
        try (PrintWriter writer = new PrintWriter(fileName)) {
            writer.println(content);
        }
    }

    // Function to generate hash using MessageDigest
    private static String generateHash(String fileName, String algorithm) throws Exception {
        MessageDigest digest = MessageDigest.getInstance(algorithm);
        byte[] hash = digest.digest(Files.readAllBytes(Path.of(fileName)));
        return bytesToHex(hash);
    }

    // Function to flip one bit in the input file
    private static void flipOneBit(String fileName) throws IOException {
        byte[] fileContent = Files.readAllBytes(Path.of(fileName));
        // Flip the least significant bit of the first byte
        fileContent[0] ^= 1;
        Files.write(Path.of(fileName), fileContent, StandardCopyOption.REPLACE_EXISTING);
    }

    // Function to convert bytes to hex
    private static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
}
