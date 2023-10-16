package Basics.filereader;

import java.io.File;
//import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

public class FileReader {
   public static void main(String[] args) throws IOException {
    File file = new File("Basics/filereader/txtfile.txt");
    try (Scanner scan = new Scanner(file)) {
        String fileContent = "";
        while(scan.hasNextLine()){
        fileContent =  fileContent.concat(scan.nextLine() + "\n");
        }


        FileWriter writer = new FileWriter("/Users/avyukt/java/Basics/filereader/newfile.txt");
        writer.write(fileContent);
        writer.close();
    }



   } 
}
