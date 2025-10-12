import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.testng.Assert;

public class UploadDownload_39 {

    public static void main(String[] args) throws IOException {

        // Test data
        String fruitName = "Apple";
        String updatedValue = "598";
        String filePath = "D:/1.Mypreparation4ccee/2.Automation QA testing/Rahul Shetty Selenium/Drivers/download.xlsx";

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

        // Open test page
        driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");

        // Download the Excel file
        driver.findElement(By.cssSelector("#downloadButton")).click();

        // Find row & column for the fruit and update its price in Excel
        int priceColumn = getColumnNumber(filePath, "price");
        int fruitRow = getRowNumber(filePath, fruitName);
        Assert.assertTrue(updateCell(filePath, fruitRow, priceColumn, updatedValue));

        // Upload updated Excel file
        WebElement upload = driver.findElement(By.cssSelector("input[type='file']"));
        upload.sendKeys(filePath);

        // Wait for success toast message
        By toastLocator = By.cssSelector(".Toastify__toast-body div:nth-child(2)");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));

        String toastMessage = driver.findElement(toastLocator).getText();
        System.out.println("Toast Message: " + toastMessage);
        Assert.assertEquals(toastMessage, "Updated Excel Data Successfully.");

        // Wait until toast disappears
        wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));

        // Verify updated value on the webpage
        String priceColumnId = driver.findElement(By.xpath("//div[text()='Price']"))
                                     .getAttribute("data-column-id");

        String actualPrice = driver.findElement(By.xpath(
                "//div[text()='" + fruitName + "']/parent::div/parent::div/div[@id='cell-" 
                + priceColumnId + "-undefined']")).getText();

        System.out.println("Actual Price from UI: " + actualPrice);
        Assert.assertEquals(actualPrice, updatedValue);
    }

    /**
     * Updates a cell value in the Excel file
     */
    private static boolean updateCell(String filePath, int row, int col, String updatedValue) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        Row rowField = sheet.getRow(row - 1);  // Adjust for 0-based index
        Cell cellField = rowField.getCell(col - 1);
        cellField.setCellValue(updatedValue);

        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);

        // Cleanup
        workbook.close();
        fis.close();
        fos.close();
        return true;
    }

    /**
     * Finds the column index for a given column name
     */
    private static int getColumnNumber(String filePath, String colName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        Iterator<Row> rows = sheet.iterator();
        Row firstRow = rows.next();
        Iterator<Cell> cells = firstRow.cellIterator();

        int index = 1, column = 0;
        while (cells.hasNext()) {
            Cell cell = cells.next();
            if (cell.getStringCellValue().equalsIgnoreCase(colName)) {
                column = index;
            }
            index++;
        }

        workbook.close();
        fis.close();

        System.out.println("Column for " + colName + " is: " + column);
        return column;
    }

    /**
     * Finds the row index containing the given text
     */
    private static int getRowNumber(String filePath, String text) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        Iterator<Row> rows = sheet.iterator();
        int rowIndex = -1, index = 1;

        while (rows.hasNext()) {
            Row row = rows.next();
            Iterator<Cell> cells = row.cellIterator();

            while (cells.hasNext()) {
                Cell cell = cells.next();
                if (cell.getCellType() == CellType.STRING 
                        && cell.getStringCellValue().equalsIgnoreCase(text)) {
                    rowIndex = index;
                }
            }
            index++;
        }

        workbook.close();
        fis.close();
        return rowIndex;
    }
}
