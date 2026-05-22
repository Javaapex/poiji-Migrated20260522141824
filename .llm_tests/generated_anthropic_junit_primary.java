package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.option.PoijiOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PoijiDataFormatterTest {

    private PoijiOptions rawDataOptions;
    private PoijiOptions nonRawDataOptions;

    @BeforeEach
    void setUp() {
        rawDataOptions = PoijiOptions.PoijiOptionsBuilder.settings()
                .rawData(true)
                .build();

        nonRawDataOptions = PoijiOptions.PoijiOptionsBuilder.settings()
                .rawData(false)
                .build();
    }

    // -------------------------------------------------------------------------
    // formatRawCellContents – non-date format + rawData=true => NumberToTextConverter
    // -------------------------------------------------------------------------

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_returnsPlainNumberText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        // formatIndex=0 ("General") is not a date format
        String result = formatter.formatRawCellContents(12345.6789, 0, "General", false);
        assertEquals("12345.6789", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_integerValue_returnsPlainText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        String result = formatter.formatRawCellContents(42.0, 0, "General", false);
        assertEquals("42", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_negativeValue_returnsPlainText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        String result = formatter.formatRawCellContents(-99.5, 0, "General", false);
        assertEquals("-99.5", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_zeroValue_returnsZeroText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        String result = formatter.formatRawCellContents(0.0, 0, "General", false);
        assertEquals("0", result);
    }

    // -------------------------------------------------------------------------
    // formatRawCellContents – non-date format + rawData=false => super (DataFormatter)
    // -------------------------------------------------------------------------

    @Test
    void formatRawCellContents_nonDateFormat_rawDataFalse_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(nonRawDataOptions);
        // DataFormatter with "General" format for 42.0 typically returns "42"
        String result = formatter.formatRawCellContents(42.0, 0, "General", false);
        assertNotNull(result);
        // The super DataFormatter should still produce a reasonable string for 42.0
        assertFalse(result.isEmpty());
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataFalse_numericFormatString_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(nonRawDataOptions);
        // formatIndex=2 is "#,##0.00" which is not a date format
        String result = formatter.formatRawCellContents(1234.5, 2, "#,##0.00", false);
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    // -------------------------------------------------------------------------
    // formatRawCellContents – date format => always delegates to super regardless of rawData
    // -------------------------------------------------------------------------

    @Test
    void formatRawCellContents_dateFormat_rawDataTrue_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        // formatIndex=14 is "m/d/yy" which IS a date format
        String result = formatter.formatRawCellContents(44000.0, 14, "m/d/yy", false);
        assertNotNull(result);
        // Should NOT be the raw number text "44000" because it's a date format
        assertFalse(result.isEmpty());
        // The result should be a formatted date string, not the raw double
        assertNotEquals("44000", result);
    }

    @Test
    void formatRawCellContents_dateFormat_rawDataFalse_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(nonRawDataOptions);
        String result = formatter.formatRawCellContents(44000.0, 14, "m/d/yy", false);
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertNotEquals("44000", result);
    }

    @Test
    void formatRawCellContents_dateFormat_rawDataTrue_use1904Windowing_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        // formatIndex=15 is "d-mmm-yy" which is a date format
        String result = formatter.formatRawCellContents(44000.0, 15, "d-mmm-yy", true);
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    // -------------------------------------------------------------------------
    // formatRawCellContents – rawData=true with various numeric format strings (non-date)
    // -------------------------------------------------------------------------

    @Test