import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class TextCompressor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printMenu();
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                runCompression("raw_input.txt", "compressed.txt", "stats_output.txt");
                break;
            case "2":
                runDecompression("compressed.txt", "restored.txt");
                break;
            case "3":
                System.out.print("Enter input file path: ");
                String inFile = scanner.nextLine().trim();
                System.out.print("Enter output file path: ");
                String outFile = scanner.nextLine().trim();
                runCompression(inFile, outFile, "stats_output.txt");
                break;
            case "4":
                System.out.print("Enter compressed file path: ");
                String compFile = scanner.nextLine().trim();
                System.out.print("Enter restored file path: ");
                String restFile = scanner.nextLine().trim();
                runDecompression(compFile, restFile);
                break;
            default:
                System.out.println("Invalid option. Exiting.");
        }
        scanner.close();
    }

    // 1. Displays the CLI menu
    public static void printMenu() {
        System.out.println("=== Lossless Text Compressor & Decompressor ===");
        System.out.println("1. Compress (raw_input.txt -> compressed.txt)");
        System.out.println("2. Decompress (compressed.txt -> restored.txt)");
        System.out.println("3. Compress custom file");
        System.out.println("4. Decompress custom file");
        System.out.print("Select mode (1-4): ");
    }

    // 2. Orchestrates the compression workflow
    public static void runCompression(String inputPath, String outputPath, String statsPath) {
        try {
            String rawText = readFile(inputPath);
            String compressedText = compress(rawText);
            writeFile(outputPath, compressedText);

            String report = generateReport(inputPath, outputPath, rawText.length(), compressedText.length());
            System.out.println(report);
            writeFile(statsPath, report);
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    // 3. Orchestrates the decompression workflow
    public static void runDecompression(String inputPath, String outputPath) {
        try {
            String compressedText = readFile(inputPath);
            String restoredText = decompress(compressedText);
            writeFile(outputPath, restoredText);
            System.out.println("Decompression SUCCESS. Output saved to: " + outputPath);
        } catch (IllegalArgumentException e) {
            System.out.println("CORRUPTED FILE ERROR: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    // 4. Reads entire file content into a String
    public static String readFile(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    // 5. Writes a String to a file
    public static void writeFile(String filePath, String content) throws IOException {
        Files.write(Paths.get(filePath), content.getBytes());
    }

    // 6. Compresses raw text using Run-Length Encoding with escaping
    public static String compress(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < input.length()) {
            char current = input.charAt(i);
            int count = countConsecutive(input, i);
            result.append(count).append(escapeChar(current));
            i += count;
        }

        return result.toString();
    }

    // 7. Counts consecutive identical characters starting at a given index
    public static int countConsecutive(String text, int startIndex) {
        char target = text.charAt(startIndex);
        int count = 1;
        while (startIndex + count < text.length() && text.charAt(startIndex + count) == target) {
            count++;
        }
        return count;
    }

    // 8. Escapes digits (0-9) and backslashes (\) with a leading backslash
    public static String escapeChar(char c) {
        if (Character.isDigit(c) || c == '\\') {
            return "\\" + c;
        }
        return String.valueOf(c);
    }

    // 9. Decompresses RLE text and detects corrupted formats
    public static String decompress(String compressed) {
        if (compressed == null || compressed.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < compressed.length()) {
            // Parse multi-digit count
            StringBuilder countBuilder = new StringBuilder();
            while (i < compressed.length() && Character.isDigit(compressed.charAt(i))) {
                countBuilder.append(compressed.charAt(i));
                i++;
            }

            if (countBuilder.length() == 0) {
                throw new IllegalArgumentException(
                        "Missing run count before character '" + compressed.charAt(i) + "' at index " + i
                );
            }

            if (i >= compressed.length()) {
                throw new IllegalArgumentException(
                        "Trailing incomplete count '" + countBuilder + "' with no character."
                );
            }

            int count = Integer.parseInt(countBuilder.toString());
            char ch = compressed.charAt(i);

            // Handle escaped characters (\digit or \\)
            if (ch == '\\') {
                i++;
                if (i >= compressed.length()) {
                    throw new IllegalArgumentException("Trailing backslash '\\' with no escaped character.");
                }
                ch = compressed.charAt(i);
            }

            appendRepeated(result, ch, count);
            i++;
        }

        return result.toString();
    }

    // 10. Appends a character 'count' times to a StringBuilder
    public static void appendRepeated(StringBuilder sb, char c, int count) {
        for (int j = 0; j < count; j++) {
            sb.append(c);
        }
    }

    // 11. Calculates percentage of space saved
    public static double calculateSpaceSavedPercent(int originalSize, int compressedSize) {
        if (originalSize == 0) {
            return 0.0;
        }
        return ((double) (originalSize - compressedSize) / originalSize) * 100.0;
    }

    // 12. Generates the formatted compression report and checks for size expansion
    public static String generateReport(String inFile, String outFile, int origSize, int compSize) {
        int saved = origSize - compSize;
        double percent = calculateSpaceSavedPercent(origSize, compSize);
        String status = (compSize > origSize)
                ? "WARNING: Compression expanded file size!"
                : "SUCCESS";

        return String.format(
                "=== COMPRESSION REPORT ===%n" +
                        "Input File:   %s (%d chars)%n" +
                        "Output File:  %s (%d chars)%n" +
                        "Space Saved:  %d chars (%.2f%%)%n" +
                        "Status:       %s%n",
                inFile, origSize, outFile, compSize, saved, percent, status
        );
    }
}