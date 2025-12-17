package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingSpecificDataFromExcel {
	public static String readingSpecificData(int row, int coloumn, String filename, String sheetname) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream("C:\\Users\\Harshal Baviskar\\Downloads\\"+filename+".xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    Sheet sh = wb.getSheet(sheetname);
    return sh.getRow(row).getCell(coloumn).toString();
	}

}
