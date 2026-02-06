package utils;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriter {
	
	public static void writeData(String filePath, String data[][]) throws FileNotFoundException, IOException {
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("FormData");
		
		for(int i=0; i<data.length; i++) {
			Row row = sheet.createRow(i);
			for(int j=0; j<data[i].length; j++) {
				Cell cell = row.createCell(j);
				cell.setCellValue(data[i][j]);
			}					
		}
		
		for(int i=0; i<data[0].length; i++) {
			sheet.autoSizeColumn(i);
		}
		
		try(FileOutputStream fos = new FileOutputStream(filePath)) {
			workbook.write(fos);
			workbook.close();
			System.out.println("Excel file created at: " +filePath);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
