package utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;


public class ExcelReader {
    public static List<Map<String,String>> readExcelData(String sheetName) throws IOException {
        String filePath = "src/test/resources/testData.xlsx";

        List<Map<String,String>> dataList = new ArrayList<>();

        File file = new File(filePath);
        if(!file.exists()){
            throw new IOException("Test Data File not found in : "+filePath);
        }

        FileInputStream fis = new FileInputStream(file);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        if(sheet==null){
            workbook.close();
            throw new IOException("Sheet "+sheetName+" not found in test data excel file.");
        }

        DataFormatter dataFormatter = new DataFormatter();

        Row headerRow = sheet.getRow(0);
        if(headerRow==null){
            workbook.close();
            throw  new IOException("Header Row is missing in the test data sheet "+sheetName);
        }

        for(int i=1;i<=sheet.getLastRowNum();i++){
            Row row = sheet.getRow(i);
            if(row==null) continue;

            Map<String,String> data = new HashMap<>();
            for(int j = 0; j<row.getLastCellNum();j++){
                Cell cell = row.getCell(j);
                if(cell==null) continue;

                String columnName = headerRow.getCell(j).getStringCellValue().trim();
                String cellValue = dataFormatter.formatCellValue(cell);
                data.put(columnName,cellValue);
                            }
            dataList.add(data);

        }

        System.out.println("Hi Buddy the test data list "+dataList);


        workbook.close();
        fis.close();
        return dataList;
    }
}
