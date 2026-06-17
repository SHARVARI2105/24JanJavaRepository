package ReadingDataFromExcel;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg4 {
    static void main(String[] args) throws IOException {
        FileInputStream MyFile= new FileInputStream("C:\\Users\\gayat\\Downloads\\formula_practice_data.xlsx");
        Workbook myWorkbook = WorkbookFactory.create(MyFile);
        Sheet mySheet = myWorkbook.getSheet("Sheet2");
        //nested for loop-->to read whole data
        //row-->0-3  column-->0-6
        //outer for loop-->row and inner--->column
        for(int i=0; i<=3;i++){
            Row myRow = mySheet.getRow(i);
            for (int j=0;j<=6;j++){
                Cell myCell = myRow.getCell(j);
                System.out.print(myCell+"  " );
            } System.out.println();
        }
    }
}
