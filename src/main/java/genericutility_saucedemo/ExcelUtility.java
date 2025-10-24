package genericutility_saucedemo;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getData(String sheetName,int row,int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream f =new FileInputStream("./src/test/resources/TestData1/TestData1.xlsx");
		Workbook wb = WorkbookFactory.create(f);
		Cell c=wb.getSheet(sheetName).getRow(row).getCell(cell);
		DataFormatter df=new DataFormatter();
		String value = df.formatCellValue(c);
		return value;
		
		
	}

}
