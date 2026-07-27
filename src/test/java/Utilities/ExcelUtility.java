
package Utilities;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    FileInputStream fi;
    FileOutputStream fo;
    XSSFWorkbook workbook;
    XSSFSheet sheet;
    XSSFRow row;
    XSSFCell cell;
    

    String path;

    // Constructor
    public ExcelUtility(String path) {
        this.path = path;
    }

    // Get rowcount
    public int  getRowCount(String sheetname) throws IOException {
        
    	
    	fi=new FileInputStream(path);
    	workbook=new XSSFWorkbook(fi);
          sheet=workbook.getSheet(sheetname);
          int rowcount=sheet.getLastRowNum();
          workbook.close();
          fi.close();
          
          return rowcount;
    
    }

 // Get rowcount
    public int  getCellCount(String sheetname,int rowNo) throws IOException {
        
    	
    	fi=new FileInputStream(path);
    	workbook=new XSSFWorkbook(fi);
          sheet=workbook.getSheet(sheetname);
          int cellcount=sheet.getRow(rowNo).getLastCellNum();
          workbook.close();
          fi.close();
          
          return cellcount;
    
    }

    // Read data
    public String getCellData(String sheetName, int rowno, int col) throws IOException {
    	fi=new FileInputStream(path);
    	workbook=new XSSFWorkbook(fi);
          sheet=workbook.getSheet(sheetName);
          row=sheet.getRow(rowno);
          cell=row.getCell(col);
          
          String data;
          DataFormatter formatter=new DataFormatter();
          
          try {
          data=formatter.formatCellValue(cell); // returns formatted value of a string
          }
          catch(Exception e)
          {
        	  data="";
          }
         workbook.close();
         fi.close();
         return data;
         
        
    }

    // Write data
    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException{
    File xlfile=new File(path);
    if(!xlfile.exists())
    {
    workbook=new XSSFWorkbook();
    fo=new FileOutputStream(path);
    workbook.write(fo);
    }

    fi=new FileInputStream(path);
    workbook=new XSSFWorkbook(fi);

    if(workbook.getSheetIndex(sheetName) ==- 1) // If sheet not exists then create new Sheet
    workbook.createSheet(sheetName);
    sheet=workbook.getSheet(sheetName);
   

    if(sheet.getRow(rownum) == null)
              sheet.createRow(rownum);
    row=sheet.getRow(rownum);

    cell=row.createCell(colnum);
    cell.setCellValue(data);
    fo=new FileOutputStream(path);
    workbook.write(fo);
    workbook.close();
    fi.close();
    fo.close();
    
    }

 
}