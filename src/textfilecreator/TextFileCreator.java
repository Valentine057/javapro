package textfilecreator;

import java.io.*;
import java.net.URL;
import java.util.Scanner;

public class TextFileCreator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StringBuilder textContent = new StringBuilder();

        try {
            System.out.println("Choose input method:");
            System.out.println("1 - Enter text manually");
            System.out.println("2 - Fetch text from URL");
            System.out.print("Enter choice (1 or 2): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {

                System.out.println("Enter your text (type 'END' on a new line to finish):");

                while (true) {
                    String line = scanner.nextLine();
                    if (line.equalsIgnoreCase("END")) {
                        break;
                    }
                    textContent.append(line).append("\n");
                }

            } else if (choice == 2) {

                System.out.print("Enter URL: ");
                String urlString = scanner.nextLine();

                URL url = new URL(urlString);
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(url.openStream()));

                String line;
                while ((line = reader.readLine()) != null) {
                    textContent.append(line).append("\n");
                }
                reader.close();

            } else {
                System.out.println("Invalid choice.");
                return;
            }

            // Ask for file name
            System.out.print("Enter file name (example: output.txt): ");
            String fileName = scanner.nextLine();

            // Ask for save location
            System.out.print("Enter folder path to save (or press Enter for project folder): ");
            String folderPath = scanner.nextLine();

            File file;

            if (folderPath.isEmpty()) {
                file = new File(fileName);
            } else {
                file = new File(folderPath + File.separator + fileName);
            }

            // Write to file
            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            writer.write(textContent.toString());
            writer.close();

            System.out.println("✅ File saved successfully at: " + file.getAbsolutePath());

        } catch (FileNotFoundException e) {
            System.out.println("❌ Error: File path not found.");
        } catch (IOException e) {
            System.out.println("❌ Error: Problem reading/writing file.");
        } catch (Exception e) {
            System.out.println("❌ Unexpected error occurred.");
        }

        scanner.close();
    }
}