package ReadingDataFromExcel;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg1 {
    static void main(String[] args) throws IOException {
        FileInputStream myFile= new FileInputStream("C:\\Users\\gayat\\Downloads\\formula_practice_data.xlsx");
        //row--->0-3 column-->0-6
      String workbook=  WorkbookFactory.create(myFile).getSheet("Sheet2").getRow(0).getCell(1).getStringCellValue();
         System.out.println(workbook);

    }
}
