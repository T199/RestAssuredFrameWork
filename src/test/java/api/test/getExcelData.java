package api.test;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.Test;

public class getExcelData {
	@Test
	public void getpath() {
	String path = System.getProperty("user.dir")+"//TestData//Testinputs.xlsx";
	System.out.println(path);
	Xls_updated xl = new Xls_updated(path);
	int count = xl.getColumnCount("Sheet1");
	System.out.println("count is :"+ count);
	String s = xl.getCellData("Sheet1", "DEF",2);
	System.out.println("Methos is :" +s);
	int rc = xl.getRowCount("Sheet1");
	System.out.println("row count is: "+ rc);
	System.out.println(System.getProperty("os.name"));
	String timestamp = new SimpleDateFormat("YYYY.MM.dd.HH.mm.ss").format(new Date());
	String repName="Test-Resport"+timestamp+".html";
	System.out.println("-------"+repName);
	
	
	}

}
