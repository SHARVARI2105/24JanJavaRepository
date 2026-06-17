package ReadingDataFromExcel;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg2 {

    static void main(String[] args) throws IOException {
        FileInputStream myFile= new FileInputStream("C:\\Users\\gayat\\Downloads\\formula_practice_data.xlsx");
       Workbook MyWorkbook = WorkbookFactory.create(myFile);
        Sheet MySheet = MyWorkbook.getSheet("Sheet2");
        Row MyRow = MySheet.getRow(1);
        Cell MyCell = MyRow.getCell(3);
        CellType DataType = MyCell.getCellType();
        System.out.println(DataType);//celltype gives value in numeric,boolean.String and blank
        double NumberData = MyCell.getNumericCellValue();
        System.out.println(NumberData);
    }
}
