import java.io.*;
import java.util.Scanner;

/**
 * Java文件读写示例
 * 演示如何读取文件内容并将其写入到另一个文件
 */
public class FileReadWriteExample {
    
    /**
     * 方法1: 使用 BufferedReader 和 BufferedWriter (推荐用于文本文件)
     * 按行读取和写入,效率较高
     */
    public static void readWriteWithBuffered(String inputPath, String outputPath) {
        System.out.println("=== 方法1: 使用 BufferedReader/Writer ===");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            
            String line;
            int lineNumber = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                // 写入每一行
                writer.write(line);
                writer.newLine(); // 写入换行符
                
                System.out.printf("读取第%d行: %s%n", lineNumber, line);
            }
            
            System.out.println("文件读写完成!");
            System.out.println("源文件: " + inputPath);
            System.out.println("目标文件: " + outputPath);
            
        } catch (FileNotFoundException e) {
            System.err.println("文件未找到: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("IO错误: " + e.getMessage());
        }
    }
    
    /**
     * 方法2: 使用 Scanner 和 PrintWriter
     * 更加方便,适合处理格式化文本
     */
    public static void readWriteWithScanner(String inputPath, String outputPath) {
        System.out.println("\n=== 方法2: 使用 Scanner/PrintWriter ===");
        
        try (Scanner scanner = new Scanner(new File(inputPath));
             PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            
            int lineNumber = 0;
            
            while (scanner.hasNextLine()) {
                lineNumber++;
                String line = scanner.nextLine();
                
                // 写入并添加行号
                writer.println(lineNumber + ": " + line);
                
                System.out.println("处理行: " + line);
            }
            
            System.out.println("文件读写完成!");
            
        } catch (FileNotFoundException e) {
            System.err.println("文件未找到: " + e.getMessage());
        }
    }
    
    /**
     * 方法3: 使用 Files API (Java 7+ 推荐)
     * 简洁高效,适合一次性读写
     */
    public static void readWriteWithFilesAPI(String inputPath, String outputPath) {
        System.out.println("\n=== 方法3: 使用 Files API ===");
        
        try {
            Path inputFile = Paths.get(inputPath);
            Path outputFile = Paths.get(outputPath);
            
            // 读取所有行
            List<String> lines = Files.readAllLines(inputFile, StandardCharsets.UTF_8);
            
            // 写入文件
            Files.write(outputFile, lines, StandardCharsets.UTF_8);
            
            System.out.println("读取到 " + lines.size() + " 行");
            System.out.println("文件读写完成!");
            
        } catch (IOException e) {
            System.err.println("IO错误: " + e.getMessage());
        }
    }
    
    /**
     * 方法4: 使用字节流 (适合二进制文件或大文件)
     */
    public static void readWriteByteStream(String inputPath, String outputPath) {
        System.out.println("\n=== 方法4: 使用字节流 ===");
        
        try (FileInputStream fis = new FileInputStream(inputPath);
             FileOutputStream fos = new FileOutputStream(outputPath)) {
            
            byte[] buffer = new byte[1024]; // 1KB缓冲区
            int bytesRead;
            long totalBytes = 0;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
            
            System.out.println("共传输 " + totalBytes + " 字节");
            System.out.println("文件读写完成!");
            
        } catch (IOException e) {
            System.err.println("IO错误: " + e.getMessage());
        }
    }
    
    /**
     * 创建测试文件
     */
    public static void createTestFile(String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("这是第一行内容");
            writer.println("这是第二行内容");
            writer.println("这是第三行内容");
            writer.println("Hello, Java文件读写!");
            writer.println("最后一条测试数据");
            
            System.out.println("测试文件已创建: " + filePath);
        } catch (IOException e) {
            System.err.println("创建测试文件失败: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        // 文件路径
        String inputFile = "input.txt";
        String outputFile1 = "output1.txt";
        String outputFile2 = "output2.txt";
        String outputFile3 = "output3.txt";
        String outputFile4 = "output4.txt";
        
        // 创建测试文件
        createTestFile(inputFile);
        
        // 演示不同的读写方法
        readWriteWithBuffered(inputFile, outputFile1);
        readWriteWithScanner(inputFile, outputFile2);
        readWriteWithFilesAPI(inputFile, outputFile3);
        readWriteByteStream(inputFile, outputFile4);
        
        System.out.println("\n所有示例运行完成!");
        System.out.println("请检查生成的输出文件:");
        System.out.println("- output1.txt (BufferedReader/Writer)");
        System.out.println("- output2.txt (Scanner/PrintWriter)");
        System.out.println("- output3.txt (Files API)");
        System.out.println("- output4.txt (Byte Stream)");
    }
}
