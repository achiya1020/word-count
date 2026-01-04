import java.io.*;
 public class WordCounter {
 public static void main(String[] args) {
 String filePath = "E:\\Trainingdownloads\\InputFile1.docx";
 try {
 BufferedReader br = new BufferedReader(new FileReader(filePath));
 StringBuilder content = new StringBuilder();
 String line;
 while ((line = br.readLine()) != null) {
 content.append(line).append("\n");
 }
 br.close();
 String text = content.toString();
 int characters = text.length();
 int words = text.trim().isEmpty() ? 0 : text.trim().split("\\s+").length;
 int paragraphs = text.trim().isEmpty() ? 0 : text.trim().split("(\r?\n){2,}").length;
 System.out.println("File: " + filePath);
 System.out.println("-----------------------------");
 System.out.println("Characters: " + characters);
 System.out.println("Words: " + words);
 System.out.println("Paragraphs: " + paragraphs);
 } catch (IOException e) {
 System.out.println("Error reading file: " + e.getMessage());
 }
 }
 }
