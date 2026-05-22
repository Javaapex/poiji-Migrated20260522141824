package com.poiji.parser;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class NumberParserTest {

    private NumberParser parserUS;
    private NumberParser parserDE;

    @BeforeEach
    void setUp() {
        parserUS = new NumberParser(NumberFormat.getInstance(Locale.US));
        parserDE = new NumberParser(NumberFormat.getInstance(Locale.GERMANY));
    }

    // --- parse(String) with valid integer strings ---

    @Test
    void testParseValidInteger() {
        Number result = parserUS.parse("42");
        assertEquals(42L, result.longValue());
    }

    @Test
    void testParseValidNegativeInteger() {
        Number result = parserUS.parse("-100");
        assertEquals(-100L, result.longValue());
    }

    @Test
    void testParseValidZero() {
        Number result = parserUS.parse("0");
        assertEquals(0L, result.longValue());
    }

    // --- parse(String) with valid decimal strings ---

    @Test
    void testParseValidDecimalUS() {
        Number result = parserUS.parse("3.14");
        assertEquals(3.14, result.doubleValue(), 0.0001);
    }

    @Test
    void testParseValidDecimalGermany() {
        // Germany uses comma as decimal separator
        Number result = parserDE.parse("3,14");
        assertEquals(3.14, result.doubleValue(), 0.0001);
    }

    @Test
    void testParseValidNegativeDecimal() {
        Number result = parserUS.parse("-2.718");
        assertEquals(-2.718, result.doubleValue(), 0.0001);
    }

    // --- parse(String) with grouped numbers ---

    @Test
    void testParseGroupedNumberUS() {
        Number result = parserUS.parse("1,000,000");
        assertEquals(1_000_000L, result.longValue());
    }

    @Test
    void testParseGroupedDecimalUS() {
        Number result = parserUS.parse("1,234.56");
        assertEquals(1234.56, result.doubleValue(), 0.0001);
    }

    // --- parse(String) with null input ---

    @Test
    void testParseNullThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse(null));
    }

    // --- parse(String) with blank/empty input ---

    @Test
    void testParseEmptyStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse(""));
    }

    @Test
    void testParseBlankStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("   "));
    }

    @Test
    void testParseTabOnlyStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("\t"));
    }

    // --- parse(String) with invalid/non-numeric strings ---

    @Test
    void testParseAlphaStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("abc"));
    }

    @Test
    void testParsePartiallyNumericStringThrowsNumberFormatException() {
        // "123abc" - parsing stops at 'a', index != length => error
        assertThrows(NumberFormatException.class, () -> parserUS.parse("123abc"));
    }

    @Test
    void testParseSpecialCharactersThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("!@#"));
    }

    @Test
    void testParseStringWithLeadingSpaceThrowsNumberFormatException() {
        // Leading space is not consumed by NumberFormat.parse with ParsePosition(0)
        assertThrows(NumberFormatException.class, () -> parserUS.parse(" 42"));
    }

    @Test
    void testParseStringWithTrailingSpaceThrowsNumberFormatException() {
        // Trailing space means pos.getIndex() != value.length()
        assertThrows(NumberFormatException.class, () -> parserUS.parse("42 "));
    }

    // --- parse(String) with wrong locale decimal separator ---

    @Test
    void testParseUSDecimalWithGermanyLocaleThrowsNumberFormatException() {
        // "3.14" in Germany locale: '.' is grouping separator, so "3.14" would parse as 314 or fail
        // Actually in Germany, '.' is thousands separator; "3.14" might parse as 314 with index != length
        // Let's verify it throws or returns unexpected - we expect an exception due to partial parse
        assertThrows(NumberFormatException.class, () -> parserDE.parse("3.14"));
    }

    // --- parse(String) with large numbers ---

    @Test
    void testParseLargeNumber() {
        Number result = parserUS.parse("9999999999");
        assertEquals(9999999999L, result.longValue());
    }

    // --- parse(String) with custom NumberFormat ---

    @Test
    void testParseWithCustomDecimalFormat() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        DecimalFormat customFormat = new DecimalFormat("#,##0.000", symbols);
        NumberParser customParser = new NumberParser(customFormat);
        Number result = customParser.parse("1,234.567");
        assertEquals(