package ReadingDataFromExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class propertiesFile {
    static void main(String[] args) throws IOException {
        FileInputStream MyFile= new FileInputStream("C:\\Users\\gayat\\IdeaProjects\\untitled\\src\\Resources\\application.properties");
        Properties properties=new Properties();
        properties.load(MyFile);
       String link =properties.getProperty("url");
       System.out.println("my url is "+ link);
    }}
