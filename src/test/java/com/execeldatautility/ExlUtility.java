package com.execeldatautility;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExlUtility {

	Sheet sheet;

	ExlUtility(String path, String sheetName) throws Exception {

		FileInputStream fis = new FileInputStream(path);

		Workbook workbook = WorkbookFactory.create(fis);

		sheet = workbook.getSheet(sheetName);

	}

	public int getRowCount() {

		return sheet.getPhysicalNumberOfRows();

	}

	public int getCellCount() {
		return sheet.getRow(0).getLastCellNum();
	}

	public Object getCellData(int rowCount, int cellCount) {
		Cell cell = sheet.getRow(rowCount).getCell(cellCount);
		DataFormatter df = new DataFormatter();
		return df.formatCellValue(cell);
	}

	public Object[][] getAllData() {

		int row = getRowCount();
		int cell = getCellCount();

		Object[][] object = new Object[row - 1][cell];

		for (int i = 1; i < row; i++) {

			for (int j = 0; j< cell; j++) {

				object[i - 1][j] = getCellData(i, j);

			}
		}

		return object;

	}

}
