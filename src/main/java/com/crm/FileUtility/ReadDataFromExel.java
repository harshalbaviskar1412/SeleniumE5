package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;
import org.testng.annotations.DataProvider;

public class ReadDataFromExel {

    @DataProvider(name = "user")
    public Object[][] dwsLogin() throws EncryptedDocumentException, IOException {

        FileInputStream fis = new FileInputStream("C:\\Users\\Harshal Baviskar\\Downloads\\PracticeSheet.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");
        int rowCount = sh.getPhysicalNumberOfRows();
        int colCount = sh.getRow(0).getPhysicalNumberOfCells();
        
        Object[][] data = new Object[rowCount][colCount];
        return data;
    }
}
