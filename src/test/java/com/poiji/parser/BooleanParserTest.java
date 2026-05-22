package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BooleanParserTest {

    private BooleanParser parser;

    @BeforeEach
    void setUp() {
        parser = new BooleanParser();
    }

    @Test
    void testParseTrueLowercase() {
        Boolean result = parser.parse("true");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueUppercase() {
        Boolean result = parser.parse("TRUE");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueMixedCase() {
        Boolean result = parser.parse("True");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueWithLeadingAndTrailingSpaces() {
        Boolean result = parser.parse("  true  ");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueUppercaseWithSpaces() {
        Boolean result = parser.parse("  TRUE  ");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseFalseLowercase() {
        Boolean result = parser.parse("false");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseUppercase() {
        Boolean result = parser.parse("FALSE");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseMixedCase() {
        Boolean result = parser.parse("False");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseWithLeadingAndTrailingSpaces() {
        Boolean result = parser.parse("  false  ");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseUppercaseWithSpaces() {
        Boolean result = parser.parse("  FALSE  ");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseOneReturnsTrue() {
        Boolean result = parser.parse("1");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseOneWithSpacesReturnsTrue() {
        Boolean result = parser.parse("  1  ");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseZeroReturnsFalse() {
        Boolean result = parser.parse("0");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseZeroWithSpacesReturnsFalse() {
        Boolean result = parser.parse("  0  ");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseInvalidValueThrowsBooleanParseException() {
        BooleanParser.BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("yes")
        );
        assertTrue(exception.getMessage().contains("yes"));
    }

    @Test
    void testParseInvalidValueExceptionMessage() {
        BooleanParser.BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("invalid")
        );
        assertEquals("Can't parse value to Boolean: invalid", exception.getMessage());
    }

    @Test
    void testParseEmptyStringThrowsBooleanParseException() {
        assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("")
        );
    }

    @Test
    void testParseWhitespaceOnlyThrowsBooleanParseException() {
        assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("   ")
        );
    }

    @Test
    void testParseNumericTwoThrowsBooleanParseException() {
        assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("2")
        );
    }

    @Test
    void testParseNegativeOneThrowsBooleanParseException() {
        assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("-1")
        );
    }

    @Test
    void testParseNullThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> parser.parse(null)
        );
    }

    @Test
    void testBooleanParseExceptionIsRuntimeException() {
        BooleanParser.BooleanParseException exception = new BooleanParser.BooleanParseException("test");
        assertInstanceOf(RuntimeException.class, exception);
    }

    @Test
    void testBooleanParseExceptionMessageFormat() {
        BooleanParser.BooleanParseException exception = new BooleanParser.BooleanParseException("someValue");
        assertEquals("Can't parse value to Boolean: someValue", exception.getMessage());
    }

    @Test
    void testParseTrueAllCapsVariant() {
        Boolean result = parser.parse("tRuE");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseFalseAllCapsVariant() {
        Boolean result = parser.parse("fAlSe");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseYesThrowsBooleanParseException() {
        BooleanParser.BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("yes")
        );
        assertEquals("Can't parse