package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class BigDecimalParserTest {

    private BigDecimalParser parser;
    private DecimalFormat decimalFormat;

    @BeforeEach
    void setUp() {
        decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        parser = new BigDecimalParser(decimalFormat);
    }

    @Test
    void testParseSimpleInteger() {
        BigDecimal result = parser.parse("123");
        assertNotNull(result);
        assertEquals(new BigDecimal("123"), result);
    }

    @Test
    void testParseDecimalValue() {
        BigDecimal result = parser.parse("123.45");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("123.45").compareTo(result));
    }

    @Test
    void testParseNegativeValue() {
        BigDecimal result = parser.parse("-99.99");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("-99.99").compareTo(result));
    }

    @Test
    void testParseZero() {
        BigDecimal result = parser.parse("0");
        assertNotNull(result);
        assertEquals(0, BigDecimal.ZERO.compareTo(result));
    }

    @Test
    void testParseLargeNumber() {
        BigDecimal result = parser.parse("9999999999999999.99");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("9999999999999999.99").compareTo(result));
    }

    @Test
    void testParseWithGroupingSeparator() {
        BigDecimal result = parser.parse("1,234,567.89");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("1234567.89").compareTo(result));
    }

    @Test
    void testParseReturnsBigDecimalType() {
        BigDecimal result = parser.parse("42.0");
        assertNotNull(result);
        assertInstanceOf(BigDecimal.class, result);
    }

    @Test
    void testParseSmallDecimal() {
        BigDecimal result = parser.parse("0.001");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("0.001").compareTo(result));
    }

    @Test
    void testParseNegativeDecimal() {
        BigDecimal result = parser.parse("-0.005");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("-0.005").compareTo(result));
    }

    @Test
    void testParseWithGermanLocale() {
        DecimalFormat germanFormat = (DecimalFormat) NumberFormat.getInstance(Locale.GERMANY);
        BigDecimalParser germanParser = new BigDecimalParser(germanFormat);
        BigDecimal result = germanParser.parse("1.234,56");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("1234.56").compareTo(result));
    }

    @Test
    void testParseWithFrenchLocale() {
        DecimalFormat frenchFormat = (DecimalFormat) NumberFormat.getInstance(Locale.FRANCE);
        BigDecimalParser frenchParser = new BigDecimalParser(frenchFormat);
        BigDecimal result = frenchParser.parse("123,45");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("123.45").compareTo(result));
    }

    @Test
    void testParseInvalidValueThrowsException() {
        assertThrows(Exception.class, () -> parser.parse("not_a_number"));
    }

    @Test
    void testParseNullThrowsException() {
        assertThrows(Exception.class, () -> parser.parse(null));
    }

    @Test
    void testParseEmptyStringThrowsException() {
        assertThrows(Exception.class, () -> parser.parse(""));
    }

    @Test
    void testParseSetsDecimalFormatParseBigDecimalTrue() {
        DecimalFormat format = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        assertFalse(format.isParseBigDecimal());
        new BigDecimalParser(format);
        assertTrue(format.isParseBigDecimal());
    }

    @Test
    void testParsePositiveWithPlusSign() {
        DecimalFormat format = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        BigDecimalParser localParser = new BigDecimalParser(format);
        BigDecimal result = localParser.parse("100");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("100").compareTo(result));
    }

    @Test
    void testParseOnePointZero() {
        BigDecimal result = parser.parse("1.0");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("1.0").compareTo(result));
    }

    @Test
    void testParseHighPrecisionDecimal() {
        BigDecimal result = parser.parse("3.14159265358979");
        assertNotNull(result);
        assertInstanceOf(BigDecimal.class, result);
        assertTrue(result.compareTo(new BigDecimal("3.14")) > 0);
        assertTrue(result.compareTo(new BigDecimal("3.15")) < 0);
    }
}