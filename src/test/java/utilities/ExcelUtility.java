package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility 
{

    public static Object[][] getSheetData(String filePath, String sheetName) throws IOException 
    {

        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheet(sheetName);

        if (sheet == null) 
        {
            workbook.close();
            fis.close();
            throw new RuntimeException("Sheet not found : " + sheetName);
        }

        int lastRow = sheet.getLastRowNum();

        Row headerRow = sheet.getRow(0);

        if (headerRow == null) 
        {
            workbook.close();
            fis.close();
            throw new RuntimeException("Header row is missing.");
        }

        int cols = headerRow.getLastCellNum();

        Object[][] data = new Object[lastRow][cols];

        DataFormatter formatter = new DataFormatter();

        int dataRow = 0;

        for (int i = 1; i <= lastRow; i++) 
        {

            Row row = sheet.getRow(i);

            // Skip completely blank rows
            if (row == null) 
            {
                continue;
            }

            boolean rowEmpty = true;

            for (int j = 0; j < cols; j++) 
            {

                Cell cell = row.getCell(j);

                String value = "";

                if (cell != null) 
                {
                    value = formatter.formatCellValue(cell).trim();
                }

                if (!value.isEmpty()) 
                {
                    rowEmpty = false;
                }

                data[dataRow][j] = value;
            }

            if (!rowEmpty) 
            {
                dataRow++;
            }
        }

        
        
        workbook.close();
        fis.close();

        // Remove unused rows if blank rows were skipped
        Object[][] finalData = new Object[dataRow][cols];

        for (int i = 0; i < dataRow; i++) 
        {
            System.arraycopy(data[i], 0, finalData[i], 0, cols);
        }

        return finalData;
    }
    
    
    
}












