package ReadingDataFromExcel;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg3 {
    static void main(String[] args) throws IOException {
        FileInputStream MyFile= new FileInputStream("C:\\Users\\gayat\\Downloads\\formula_practice_data.xlsx");
        Workbook myWorkbook = WorkbookFactory.create(MyFile);
        Sheet mySheet = myWorkbook.getSheet("Sheet2");
        //colums=6 row=3
        //we use for loop for getting value of complete row
        for (int i=0; i<=6;i++){
            String Data = mySheet.getRow(0).getCell(i).getStringCellValue();
            System.out.println(Data+ " ");
        } System.out.println( " -----------");
        for (int j=0; j<=3;j++){
            String Data1 = mySheet.getRow(j).getCell(0).getStringCellValue();
            System.out.println(Data1+ " ");
        }
    }
}
