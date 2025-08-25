package DataDriven;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingExcel {

	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		FileOutputStream File = new FileOutputStream("C:\\Users\\USER\\eclipse-workspace\\TechqFlow\\TestData\\Employee.xlsx");
		XSSFWorkbook Workbook = new XSSFWorkbook();
		XSSFSheet Sheet = Workbook.createSheet();
		for(int r=0; r<2; r++) {
			XSSFRow createrRow=Sheet.createRow(r);
			for(int c=0;c<2;c++) {
				System.out.println("Enter Value :");
				String value = sc.next();
				createrRow.createCell(c).setCellValue(value);
				
			}
		}
		Workbook.write(File);
		Workbook.close();
		File.close();
	}

}
