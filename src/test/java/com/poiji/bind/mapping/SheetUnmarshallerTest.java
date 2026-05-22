package com.poiji.bind.mapping;

import com.poiji.annotation.ExcelCell;
import com.poiji.exception.PoijiException;
import com.poiji.option.PoijiOptions;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SheetUnmarshallerTest {

    @Mock
    private Sheet mockSheet;

    private PoijiOptions options;

    public static class SimpleModel {
        @ExcelCell(0)
        public String name;
    }

    @BeforeEach
    void setUp() {
        options = PoijiOptions.PoijiOptionsBuilder.settings().build();
    }

    @Test
    void testGetSheetNameReturnsEmpty() {
        when(mockSheet.getWorkbook()).thenReturn(mock(HSSFWorkbook.class));
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(mockSheet, options);
        Optional<String> result = unmarshaller.getSheetName(SimpleModel.class, options);
        assertNotNull(result);
        assertFalse(result.isPresent());
    }

    @Test
    void testGetSheetNameReturnsEmptyForAnyType() {
        when(mockSheet.getWorkbook()).thenReturn(mock(HSSFWorkbook.class));
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(mockSheet, options);
        Optional<String> result = unmarshaller.getSheetName(String.class, options);
        assertEquals(Optional.empty(), result);
    }

    @Test
    void testUnmarshalThrowsPoijiExceptionForUnsupportedWorkbook() {
        Workbook unsupportedWorkbook = mock(Workbook.class);
        when(mockSheet.getWorkbook()).thenReturn(unsupportedWorkbook);

        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(mockSheet, options);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        assertThrows(PoijiException.class, () -> unmarshaller.unmarshal(SimpleModel.class, consumer));
    }

    @Test
    void testUnmarshalWithHSSFWorkbookDoesNotThrow() {
        HSSFWorkbook hssfWorkbook = new HSSFWorkbook();
        Sheet realSheet = hssfWorkbook.createSheet("TestSheet");

        PoijiOptions opts = PoijiOptions.PoijiOptionsBuilder.settings().build();
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet, opts);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        assertDoesNotThrow(() -> unmarshaller.unmarshal(SimpleModel.class, consumer));
    }

    @Test
    void testUnmarshalWithXSSFWorkbookDoesNotThrow() {
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook();
        Sheet realSheet = xssfWorkbook.createSheet("TestSheet");

        PoijiOptions opts = PoijiOptions.PoijiOptionsBuilder.settings().build();
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet, opts);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        assertDoesNotThrow(() -> unmarshaller.unmarshal(SimpleModel.class, consumer));
    }

    @Test
    void testUnmarshalWithHSSFWorkbookReturnsEmptyListForEmptySheet() {
        HSSFWorkbook hssfWorkbook = new HSSFWorkbook();
        Sheet realSheet = hssfWorkbook.createSheet("TestSheet");

        PoijiOptions opts = PoijiOptions.PoijiOptionsBuilder.settings().build();
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet, opts);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        unmarshaller.unmarshal(SimpleModel.class, consumer);

        assertTrue(results.isEmpty());
    }

    @Test
    void testUnmarshalWithXSSFWorkbookReturnsEmptyListForEmptySheet() {
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook();
        Sheet realSheet = xssfWorkbook.createSheet("TestSheet");

        PoijiOptions opts = PoijiOptions.PoijiOptionsBuilder.settings().build();
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet, opts);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        unmarshaller.unmarshal(SimpleModel.class, consumer);

        assertTrue(results.isEmpty());
    }

    @Test
    void testWorkbookReturnsSheetWorkbook() {
        HSSFWorkbook hssfWorkbook = new HSSFWorkbook();
        Sheet realSheet = hssfWorkbook.createSheet("TestSheet");

        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet