import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;

public class SmartFileOrganizer {

    // 🔢 Global counters
    static int totalFiles = 0;

    // 📊 Store category counts
    static HashMap<String, Integer> categoryCount = new HashMap<>();

    public static void main(String[] args) {

        // 👉 Change path if needed
        String directoryPath = "C:\\Users\\kteja\\Downloads";

        File directory = new File(directoryPath);

        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("❌ Invalid directory path!");
            return;
        }

        // Start organizing
        organizeFiles(directory, directory);

        // 📊 Print summary
        System.out.println("\n===== SUMMARY =====");
        System.out.println("Total files processed: " + totalFiles);

        for (String category : categoryCount.keySet()) {
            System.out.println(category + " : " + categoryCount.get(category));
        }

        System.out.println("✅ File organization completed!");
    }

    public static void organizeFiles(File currentDir, File baseDir) {

        File[] files = currentDir.listFiles();
        if (files == null) return;

        for (File file : files) {

            if (file.isDirectory()) {
                organizeFiles(file, baseDir);
                continue;
            }

            totalFiles++; // 🔢 count file

            String fileName = file.getName();
            String extension = getFileExtension(fileName);

            String folderName = getFolderName(extension);

            // 📊 Update category count
            categoryCount.put(folderName,
                    categoryCount.getOrDefault(folderName, 0) + 1);

            File newFolder = new File(baseDir + File.separator + folderName);

            if (!newFolder.exists()) {
                newFolder.mkdir();
            }

            try {
                Path sourcePath = file.toPath();
                Path targetPath = new File(newFolder, fileName).toPath();

                Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Moved: " + fileName + " → " + folderName);

            } catch (Exception e) {
                System.out.println("Error moving: " + fileName);
            }
        }
    }

    public static String getFileExtension(String fileName) {
        int lastIndex = fileName.lastIndexOf(".");
        if (lastIndex == -1) return "";
        return fileName.substring(lastIndex + 1).toLowerCase();
    }

    public static String getFolderName(String extension) {

        switch (extension) {

            case "jpg":
            case "jpeg":
            case "png":
            case "gif":
            case "avif":
                return "Images";

            case "mp4":
            case "mkv":
            case "avi":
                return "Videos";

            case "pdf":
            case "doc":
            case "docx":
            case "txt":
            case "ppt":
            case "pptx":
                return "Documents";

            case "mp3":
            case "wav":
                return "Music";

            case "exe":
            case "msi":
            case "jar":
                return "Applications";

            case "zip":
            case "rar":
                return "Archives";

            default:
                return "Others";
        }
    }
}