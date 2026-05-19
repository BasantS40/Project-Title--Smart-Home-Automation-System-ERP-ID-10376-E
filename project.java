import java.util.Scanner;

class FileData {
    private String fileName;
    private double originalSize;
    private double compressedSize;

    // Constructor
    FileData(String fileName, double originalSize) {
        this.fileName = fileName;
        this.originalSize = originalSize;
    }

    // Compression Method
    public void compressFile() {
        compressedSize = originalSize * 0.5; // 50% compression
        System.out.println("\nFile Compressed Successfully!");
    }

    // Decompression Method
    public void decompressFile() {
        compressedSize = originalSize;
        System.out.println("\nFile Decompressed Successfully!");
    }

    // Display Details
    public void displayDetails() {
        System.out.println("\n----- File Details -----");
        System.out.println("File Name : " + fileName);
        System.out.println("Original Size : " + originalSize + " MB");
        System.out.println("Compressed Size : " + compressedSize + " MB");
    }
}

public class project {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String fileName;
        double fileSize;
        int choice;

        System.out.println("===== File Compression Simulator =====");

        System.out.print("Enter File Name: ");
        fileName = sc.nextLine();

        System.out.print("Enter File Size (MB): ");
        fileSize = sc.nextDouble();

        FileData file = new FileData(fileName, fileSize);

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Compress File");
            System.out.println("2. Decompress File");
            System.out.println("3. Display File Details");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    file.compressFile();
                    break;

                case 2:
                    file.decompressFile();
                    break;

                case 3:
                    file.displayDetails();
                    break;

                case 4:
                    System.out.println("\nThank You!");
                    break;

                default:
                    System.out.println("\nInvalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}