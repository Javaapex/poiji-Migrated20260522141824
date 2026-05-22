package com.poiji.exception;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class HeaderMissingExceptionTest {

    @Test
    void testConstructorAndMessageStoredCorrectly() {
        Set<Integer> intHeaders = Set.of(1, 2, 3);
        Set<String> strHeaders = Set.of("Name", "Age");

        HeaderMissingException exception = new HeaderMissingException("Header missing", intHeaders, strHeaders);

        assertEquals("Header missing", exception.getMessage());
    }

    @Test
    void testGetMissingExcelCellHeadersReturnsCorrectSet() {
        Set<Integer> intHeaders = Set.of(10, 20, 30);
        Set<String> strHeaders = Set.of("Column1");

        HeaderMissingException exception = new HeaderMissingException("Missing headers", intHeaders, strHeaders);

        Set<Integer> result = exception.getMissingExcelCellHeaders();
        assertEquals(3, result.size());
        assertTrue(result.contains(10));
        assertTrue(result.contains(20));
        assertTrue(result.contains(30));
    }

    @Test
    void testGetMissingExcelCellNameHeadersReturnsCorrectSet() {
        Set<Integer> intHeaders = Set.of(1);
        Set<String> strHeaders = Set.of("FirstName", "LastName", "Email");

        HeaderMissingException exception = new HeaderMissingException("Missing name headers", intHeaders, strHeaders);

        Set<String> result = exception.getMissingExcelCellNameHeaders();
        assertEquals(3, result.size());
        assertTrue(result.contains("FirstName"));
        assertTrue(result.contains("LastName"));
        assertTrue(result.contains("Email"));
    }

    @Test
    void testMissingExcelCellHeadersIsImmutable() {
        Set<Integer> intHeaders = new HashSet<>();
        intHeaders.add(5);
        Set<String> strHeaders = Set.of("Col");

        HeaderMissingException exception = new HeaderMissingException("Test", intHeaders, strHeaders);

        Set<Integer> result = exception.getMissingExcelCellHeaders();
        assertThrows(UnsupportedOperationException.class, () -> result.add(99));
    }

    @Test
    void testMissingExcelCellNameHeadersIsImmutable() {
        Set<Integer> intHeaders = Set.of(1);
        Set<String> strHeaders = new HashSet<>();
        strHeaders.add("Header1");

        HeaderMissingException exception = new HeaderMissingException("Test", intHeaders, strHeaders);

        Set<String> result = exception.getMissingExcelCellNameHeaders();
        assertThrows(UnsupportedOperationException.class, () -> result.add("NewHeader"));
    }

    @Test
    void testOriginalSetMutationDoesNotAffectStoredSet() {
        Set<Integer> intHeaders = new HashSet<>();
        intHeaders.add(1);
        intHeaders.add(2);
        Set<String> strHeaders = new HashSet<>();
        strHeaders.add("Col1");

        HeaderMissingException exception = new HeaderMissingException("Test", intHeaders, strHeaders);

        intHeaders.add(999);
        strHeaders.add("ExtraCol");

        assertEquals(2, exception.getMissingExcelCellHeaders().size());
        assertFalse(exception.getMissingExcelCellHeaders().contains(999));

        assertEquals(1, exception.getMissingExcelCellNameHeaders().size());
        assertFalse(exception.getMissingExcelCellNameHeaders().contains("ExtraCol"));
    }

    @Test
    void testEmptySetsAreHandledCorrectly() {
        Set<Integer> intHeaders = Collections.emptySet();
        Set<String> strHeaders = Collections.emptySet();

        HeaderMissingException exception = new HeaderMissingException("No headers", intHeaders, strHeaders);

        assertEquals("No headers", exception.getMessage());
        assertTrue(exception.getMissingExcelCellHeaders().isEmpty());
        assertTrue(exception.getMissingExcelCellNameHeaders().isEmpty());
    }

    @Test
    void testExceptionIsInstanceOfPoijiException() {
        Set<Integer> intHeaders = Set.of(1);
        Set<String> strHeaders = Set.of("Col");

        HeaderMissingException exception = new HeaderMissingException("Test", intHeaders, strHeaders);

        assertInstanceOf(PoijiException.class, exception);
        assertInstanceOf(RuntimeException.class, exception);
    }

    @Test
    void testExceptionCanBeThrownAndCaught() {
        Set<Integer> intHeaders = Set.of(3, 4);
        Set<String> strHeaders = Set.of("MissingCol");

        HeaderMissingException thrown = assertThrows(HeaderMissingException.class, () -> {
            throw new HeaderMissingException("Thrown exception", intHeaders, strHeaders);
        });

        assertEquals("Thrown exception", thrown.getMessage());
        assertEquals(2, thrown.getMissingExcelCellHeaders().size());
        assertEquals(1, thrown.getMissingExcelCellNameHeaders().size());
        assertTrue(thrown.getMissingExcelCellNameHeaders().contains("MissingCol"));
    }

    @Test
    void testSingleElementSets() {
        Set<Integer> intHeaders = Set.of(42);
        Set<String> strHeaders = Set.of("OnlyHeader");

        HeaderMissingException exception = new HeaderMissingException("Single element", intHeaders, strHeaders);

        assertEquals(1, exception.getMissingExcelCellHeaders().size());
        assertTrue(exception.getMissingExcelCellHeaders().contains(42));
        assertEquals(1, exception.getMissingExcelCellNameHeaders().size());
        assertTrue(exception.getMissingEx