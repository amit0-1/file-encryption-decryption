package Level2.Task3;

import java.io.*;

import java.util.Scanner;

public class FileEncryptionDecryption {
    private static final int SHIFT = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== File Encryption/Decryption ===");
        System.out.println("Enter file path: ");

        String filePath = sc.nextLine();

        System.out.println("Enter output file path: ");
        String outputPath  =sc.nextLine();

        System.out.println("Choose operation (encrypt/decrypt): ");
        String choice = sc.nextLine().toLowerCase();

        try {
            String content = readFile(filePath);

            String result;
            if (choice.equals("encrypt")) {
                result = encrypt(content);
                System.out.println("File encrypted successfully!");
            } else if (choice.equals("decrypt")) {
                result = decrypt(content);
                System.out.println("File decrypted successfully!");
            } else {
                System.out.println("Invalid choice. Use 'encrypt' or 'decrypt' ." );
            return;
            }

            writeFile(outputPath, result);
            System.out.println("Output saved to: "+outputPath);
        } catch (IOException e) {
            System.out.println("Error: "+e.getMessage());
        }
        sc.close();
    }

    private static String readFile(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        StringBuilder sb = new StringBuilder();
        String line;
        while((line = reader.readLine()) != null) {
            sb.append(line).append("\n");
        }
        reader.close();
        return sb.toString();
    }

    public static void writeFile(String path, String content) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(path));
        writer.write(content);
        writer.close();
    }

    private static String encrypt(String text) {
        StringBuilder sb = new StringBuilder();
        for(char c : text.toCharArray()) {
            sb.append((char) (c+SHIFT));
        }
    return sb.toString();
    }

    private static String decrypt(String text) {
        StringBuilder sb = new StringBuilder();
        for(char c : text.toCharArray()) {
            sb.append((char)(c-SHIFT));
        }
    return sb.toString();
    }
}
