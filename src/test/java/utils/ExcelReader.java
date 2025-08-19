package utils;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
	public static Row row;
	public static Cell cell;
	public static String readData(String path,String sheetName,int rowNum, int colNum) throws IOException {
		workbook = new XSSFWorkbook(path);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(colNum);
		return cell.getStringCellValue();

	}

}