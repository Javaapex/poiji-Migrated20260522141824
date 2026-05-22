package com.poiji.bind.mapping;

import org.apache.poi.xssf.model.StylesTable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PoijiNumberFormatTest {

    private PoijiNumberFormat poijiNumberFormat;

    @Mock
    private StylesTable stylesTable;

    @BeforeEach
    void setUp() {
        poijiNumberFormat = new PoijiNumberFormat();
    }

    @Test
    void testPutAndGetNumberFormat_basicCase() {
        short index = 1;
        String fmt = "#,##0.00";

        poijiNumberFormat.putNumberFormat(index, fmt);

        String result = poijiNumberFormat.getNumberFormatAt(index);
        assertEquals("#,##0.00", result);
    }

    @Test
    void testPutAndGetNumberFormat_multipleFormats() {
        poijiNumberFormat.putNumberFormat((short) 1, "#,##0.00");
        poijiNumberFormat.putNumberFormat((short) 2, "0.00%");
        poijiNumberFormat.putNumberFormat((short) 3, "yyyy-MM-dd");

        assertEquals("#,##0.00", poijiNumberFormat.getNumberFormatAt((short) 1));
        assertEquals("0.00%", poijiNumberFormat.getNumberFormatAt((short) 2));
        assertEquals("yyyy-MM-dd", poijiNumberFormat.getNumberFormatAt((short) 3));
    }

    @Test
    void testGetNumberFormatAt_nonExistentKey_returnsNull() {
        String result = poijiNumberFormat.getNumberFormatAt((short) 99);
        assertNull(result);
    }

    @Test
    void testPutNumberFormat_overwritesExistingFormat() {
        short index = 5;
        poijiNumberFormat.putNumberFormat(index, "original_format");
        poijiNumberFormat.putNumberFormat(index, "updated_format");

        String result = poijiNumberFormat.getNumberFormatAt(index);
        assertEquals("updated_format", result);
    }

    @Test
    void testPutNumberFormat_withZeroIndex() {
        short index = 0;
        String fmt = "General";

        poijiNumberFormat.putNumberFormat(index, fmt);

        assertEquals("General", poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testPutNumberFormat_withMaxShortValue() {
        short index = Short.MAX_VALUE;
        String fmt = "0.000";

        poijiNumberFormat.putNumberFormat(index, fmt);

        assertEquals("0.000", poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testPutNumberFormat_withNullFormat() {
        short index = 10;
        poijiNumberFormat.putNumberFormat(index, null);

        assertNull(poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testPutNumberFormat_withEmptyStringFormat() {
        short index = 7;
        poijiNumberFormat.putNumberFormat(index, "");

        assertEquals("", poijiNumberFormat.getNumberFormatAt(index));
    }

    @Test
    void testGetNumberFormatAt_emptyMap_returnsNull() {
        assertNull(poijiNumberFormat.getNumberFormatAt((short) 0));
        assertNull(poijiNumberFormat.getNumberFormatAt((short) 1));
    }

    @Test
    void testOverrideExcelNumberFormats_callsStylesPutForEachEntry() {
        poijiNumberFormat.putNumberFormat((short) 1, "#,##0.00");
        poijiNumberFormat.putNumberFormat((short) 2, "0.00%");

        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);

        verify(stylesTable, times(1)).putNumberFormat((short) 1, "#,##0.00");
        verify(stylesTable, times(1)).putNumberFormat((short) 2, "0.00%");
    }

    @Test
    void testOverrideExcelNumberFormats_emptyMap_noInteractionWithStyles() {
        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);

        verifyNoInteractions(stylesTable);
    }

    @Test
    void testOverrideExcelNumberFormats_singleEntry_callsStylesOnce() {
        poijiNumberFormat.putNumberFormat((short) 3, "yyyy-MM-dd");

        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);

        verify(stylesTable, times(1)).putNumberFormat((short) 3, "yyyy-MM-dd");
        verifyNoMoreInteractions(stylesTable);
    }

    @Test
    void testOverrideExcelNumberFormats_withNullFormat_stillCallsStyles() {
        poijiNumberFormat.putNumberFormat((short) 4, null);

        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);

        verify(stylesTable, times(1)).putNumberFormat((short) 4, null);
    }

    @Test
    void testPutNumberFormat_negativeIndex() {
        short index = -1;
        String fmt = "negative_index_format";

        poijiNumberFormat.putNumberFormat(index, fmt);

        assertEquals("negative_index_format", poijiNumberFormat.getNumberFormatAt(index));
    }