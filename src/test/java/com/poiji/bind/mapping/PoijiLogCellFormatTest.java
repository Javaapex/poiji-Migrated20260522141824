package com.poiji.bind.mapping;

import org.apache.poi.ss.util.CellAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiLogCellFormatTest {

    private PoijiLogCellFormat poijiLogCellFormat;

    @BeforeEach
    void setUp() {
        poijiLogCellFormat = new PoijiLogCellFormat();
    }

    @Test
    void testFormatsInitiallyEmpty() {
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertNotNull(formats);
        assertEquals(0, formats.size());
    }

    @Test
    void testFormatsReturnsSameListInstance() {
        List<PoijiLogCellFormat.InternalCellFormat> formats1 = poijiLogCellFormat.formats();
        List<PoijiLogCellFormat.InternalCellFormat> formats2 = poijiLogCellFormat.formats();
        assertSame(formats1, formats2);
    }

    @Test
    void testAddFormatIncreasesListSize() {
        CellAddress cellAddress = new CellAddress(0, 0);
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "General", "NUMERIC", "style1");
        assertEquals(1, poijiLogCellFormat.formats().size());
    }

    @Test
    void testAddFormatMultipleTimesIncreasesListSize() {
        CellAddress cellAddress1 = new CellAddress(0, 0);
        CellAddress cellAddress2 = new CellAddress(1, 1);
        CellAddress cellAddress3 = new CellAddress(2, 2);

        poijiLogCellFormat.addFormat(cellAddress1, (short) 1, "General", "NUMERIC", "style1");
        poijiLogCellFormat.addFormat(cellAddress2, (short) 2, "yyyy-MM-dd", "STRING", "style2");
        poijiLogCellFormat.addFormat(cellAddress3, (short) 3, "#,##0", "BOOLEAN", "style3");

        assertEquals(3, poijiLogCellFormat.formats().size());
    }

    @Test
    void testAddFormatStoresCellAddressCorrectly() {
        CellAddress cellAddress = new CellAddress(3, 5);
        poijiLogCellFormat.addFormat(cellAddress, (short) 10, "General", "NUMERIC", "styleX");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(cellAddress, format.getCellAddress());
    }

    @Test
    void testAddFormatStoresFormatIndexCorrectly() {
        CellAddress cellAddress = new CellAddress(0, 0);
        short expectedIndex = 42;
        poijiLogCellFormat.addFormat(cellAddress, expectedIndex, "General", "NUMERIC", "style1");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedIndex, format.getFormatIndex());
    }

    @Test
    void testAddFormatStoresFormatStringCorrectly() {
        CellAddress cellAddress = new CellAddress(0, 0);
        String expectedFormatString = "yyyy-MM-dd";
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, expectedFormatString, "STRING", "style1");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedFormatString, format.getFormatString());
    }

    @Test
    void testAddFormatStoresCellTypeCorrectly() {
        CellAddress cellAddress = new CellAddress(0, 0);
        String expectedCellType = "BOOLEAN";
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "General", expectedCellType, "style1");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedCellType, format.getCellType());
    }

    @Test
    void testAddFormatStoresCellStyleStrCorrectly() {
        CellAddress cellAddress = new CellAddress(0, 0);
        String expectedStyleStr = "myCustomStyle";
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "General", "NUMERIC", expectedStyleStr);

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedStyleStr, format.getCellStypeStr());
    }

    @Test
    void testAddFormatWithNullCellAddress() {
        poijiLogCellFormat.addFormat(null, (short) 0, "General", "NUMERIC", "style1");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertNull(format.getCellAddress());
    }

    @Test
    void testAddFormatWithNullFormatString() {
        CellAddress cellAddress = new CellAddress(0, 0);
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, null, "NUMERIC", "style1");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertNull(format.getFormatString());
    }

    @Test
    void testAddFormatWithNullC