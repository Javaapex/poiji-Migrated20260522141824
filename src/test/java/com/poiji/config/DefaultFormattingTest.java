package com.poiji.config;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.option.PoijiOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DefaultFormattingTest {

    private DefaultFormatting defaultFormatting;

    @Mock
    private PoijiOptions options;

    @BeforeEach
    void setUp() {
        defaultFormatting = new DefaultFormatting();
    }

    @Test
    void testTransform_noCaseInsensitive_noIgnoreWhitespaces_returnsOriginalValue() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "Hello World");

        assertEquals("Hello World", result);
    }

    @Test
    void testTransform_caseInsensitiveTrue_convertsToLowerCase() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "Hello World");

        assertEquals("hello world", result);
    }

    @Test
    void testTransform_ignoreWhitespacesTrue_trimsValue() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  Hello World  ");

        assertEquals("Hello World", result);
    }

    @Test
    void testTransform_caseInsensitiveAndIgnoreWhitespaces_convertsToLowerCaseAndTrims() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  Hello World  ");

        assertEquals("hello world", result);
    }

    @Test
    void testTransform_emptyString_returnsEmptyString() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "");

        assertEquals("", result);
    }

    @Test
    void testTransform_emptyStringWithCaseInsensitive_returnsEmptyString() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "");

        assertEquals("", result);
    }

    @Test
    void testTransform_emptyStringWithIgnoreWhitespaces_returnsEmptyString() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "");

        assertEquals("", result);
    }

    @Test
    void testTransform_whitespaceOnlyString_withIgnoreWhitespaces_returnsEmptyString() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "     ");

        assertEquals("", result);
    }

    @Test
    void testTransform_whitespaceOnlyString_withoutIgnoreWhitespaces_returnsWhitespace() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "     ");

        assertEquals("     ", result);
    }

    @Test
    void testTransform_allUpperCaseWithCaseInsensitive_convertsToLowerCase() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "HELLO WORLD");

        assertEquals("hello world", result);
    }

    @Test
    void testTransform_mixedCaseWithLeadingTrailingSpaces_bothOptionsTrue() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  HELLO World  ");

        assertEquals("hello world", result);
    }

    @Test
    void testTransform_singleCharacter_caseInsensitive() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "A");

        assertEquals("a", result);
    }

    @Test
    void testTransform_singleCharacter_noOptions() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "A");

        assertEquals("A", result);
    }

    @Test
    void testTransform_valueWithInternalSpaces_ignoreWhitespacesOnlyTrimsEnds() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgn