//package Utility;
//import java.io.FileInputStream;
//import java.io.IOException;
//
//import org.apache.poi.EncryptedDocumentException;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//
//import org.testng.annotations.DataProvider;
//
//
//public class TestData {
//	
//	@DataProvider
//	public Object[][] dataProviderCode() throws EncryptedDocumentException, IOException
//	{
//		FileInputStream fis=new FileInputStream("C:\\Users\\Atul\\eclipse-workspace\\AmazonProject\\ExcelSheetOfTestData\\AmazonTestData.xlsx");
//		Workbook openSheet=WorkbookFactory.create(fis);
//		String UserIdValid=openSheet.getSheet("LoginCredentials").getRow(2).getCell(0).getStringCellValue();
//		String PasswordInValid=openSheet.getSheet("LoginCredentials").getRow(2).getCell(1).getStringCellValue();
//		
//		Object[][] objAsData=new Object[2][2];
//		objAsData [2][0]=UserIdValid;
//		objAsData [2][1]=PasswordInValid;
//		
//		return objAsData;
//	}
//	
//	
//}

package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

public class TestData {
//
//    @DataProvider(name="dataProviderCode")
//    public Object[][] dataProviderCode() throws EncryptedDocumentException, IOException {
//        FileInputStream fis = new FileInputStream(
//            "C:\\Users\\Atul\\eclipse-workspace\\AmazonProject\\ExcelSheetOfTestData\\AmazonTestData.xlsx"
//        );
//        Workbook openSheet = WorkbookFactory.create(fis);
//
//        // Row index starts at 0 → so row(2) = 3rd row in Excel
//        String userId = openSheet.getSheet("LoginCredentials").getRow(2).getCell(0).getStringCellValue();
//        String password = openSheet.getSheet("LoginCredentials").getRow(2).getCell(1).getStringCellValue();
//        
//        String userId1 = openSheet.getSheet("LoginCredentials").getRow(1).getCell(0).getStringCellValue();
//        String password2 = openSheet.getSheet("LoginCredentials").getRow(1).getCell(1).getStringCellValue();
//
//       /* Object[][] objAsData = new Object[1][2];
//        objAsData[0][0] = userId;
//        objAsData[0][1] = password;*/
//        Object[][] objAsData = new Object[2][2];
//        objAsData[0][0] = userId1;//valid
//        objAsData[0][1] = password2;//valid
//        
//        objAsData[1][0] = userId;//valid
//        objAsData[1][1] = password;//invalid
//
//        return objAsData;
//    }
	
	@DataProvider(name="dataProviderCode")
    public Object[][] dataProviderCode(ITestContext context) throws EncryptedDocumentException, IOException {
        // Read rowIndex parameter from testng.xml
        String rowIndexParam = context.getCurrentXmlTest().getParameter("rowIndex");
        //int rowIndex = (rowIndexParam != null) ? Integer.parseInt(rowIndexParam) : 0; // default to 0 if not provided//this is if else in one line
        int rowIndex = Integer.parseInt(rowIndexParam); //converting string value to int 
        FileInputStream fis = new FileInputStream(
            "C:\\Users\\Atul\\eclipse-workspace\\AmazonProject\\ExcelSheetOfTestData\\AmazonTestData.xlsx"
        );
        Workbook openSheet = WorkbookFactory.create(fis);

        // Fetch data from the specified row
        String userId = openSheet.getSheet("LoginCredentials").getRow(rowIndex).getCell(0).getStringCellValue();
        String password = openSheet.getSheet("LoginCredentials").getRow(rowIndex).getCell(1).getStringCellValue();

        // Return only that row
        Object[][] objAsData = new Object[1][2];
        objAsData[0][0] = userId;
        objAsData[0][1] = password;

        return objAsData;
    }

}