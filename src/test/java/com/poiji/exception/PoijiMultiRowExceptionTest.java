package com.poiji.exception;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiMultiRowExceptionTest {

    @Test
    void testConstructorAndGetMessage() {
        List<PoijiMultiRowException.PoijiRowSpecificException> errors = new ArrayList<>();
        PoijiMultiRowException exception = new PoijiMultiRowException("Test error message", errors);

        assertEquals("Test error message", exception.getMessage());
    }

    @Test
    void testGetErrorsReturnsProvidedList() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException("ColumnA", "fieldA", 1);
        List<PoijiMultiRowException.PoijiRowSpecificException> errors = Arrays.asList(rowException);

        PoijiMultiRowException exception = new PoijiMultiRowException("Some error", errors);

        List<PoijiMultiRowException.PoijiRowSpecificException> result = exception.getErrors();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertSame(rowException, result.get(0));
    }

    @Test
    void testGetErrorsWithEmptyList() {
        List<PoijiMultiRowException.PoijiRowSpecificException> errors = Collections.emptyList();
        PoijiMultiRowException exception = new PoijiMultiRowException("No errors", errors);

        List<PoijiMultiRowException.PoijiRowSpecificException> result = exception.getErrors();
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testGetErrorsWithMultipleEntries() {
        PoijiMultiRowException.PoijiRowSpecificException e1 =
                new PoijiMultiRowException.PoijiRowSpecificException("Col1", "field1", 2);
        PoijiMultiRowException.PoijiRowSpecificException e2 =
                new PoijiMultiRowException.PoijiRowSpecificException("Col2", "field2", 3);
        PoijiMultiRowException.PoijiRowSpecificException e3 =
                new PoijiMultiRowException.PoijiRowSpecificException("Col3", "field3", 4);

        List<PoijiMultiRowException.PoijiRowSpecificException> errors = Arrays.asList(e1, e2, e3);
        PoijiMultiRowException exception = new PoijiMultiRowException("Multiple errors", errors);

        List<PoijiMultiRowException.PoijiRowSpecificException> result = exception.getErrors();
        assertEquals(3, result.size());
        assertSame(e1, result.get(0));
        assertSame(e2, result.get(1));
        assertSame(e3, result.get(2));
    }

    @Test
    void testIsInstanceOfPoijiException() {
        PoijiMultiRowException exception = new PoijiMultiRowException("msg", Collections.emptyList());
        assertTrue(exception instanceof PoijiException);
    }

    @Test
    void testIsInstanceOfRuntimeException() {
        PoijiMultiRowException exception = new PoijiMultiRowException("msg", Collections.emptyList());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testCanBeThrownAndCaught() {
        List<PoijiMultiRowException.PoijiRowSpecificException> errors = new ArrayList<>();
        errors.add(new PoijiMultiRowException.PoijiRowSpecificException("Col", "field", 5));

        PoijiMultiRowException thrown = assertThrows(PoijiMultiRowException.class, () -> {
            throw new PoijiMultiRowException("thrown message", errors);
        });

        assertEquals("thrown message", thrown.getMessage());
        assertEquals(1, thrown.getErrors().size());
    }

    @Test
    void testRowSpecificExceptionGetColumnName() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException("MyColumn", "myField", 10);

        assertEquals("MyColumn", rowException.getColumnName());
    }

    @Test
    void testRowSpecificExceptionGetFieldName() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException("MyColumn", "myField", 10);

        assertEquals("myField", rowException.getFieldName());
    }

    @Test
    void testRowSpecificExceptionGetRowNum() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException("MyColumn", "myField", 10);

        assertEquals(Integer.valueOf(10), rowException.getRowNum());
    }

    @Test
    void testRowSpecificExceptionMessage() {
        PoijiMultiRowException.PoijiRowSpecificException rowException =
                new PoijiMultiRowException.PoijiRowSpecificException("ColumnX", "fieldY", 7);

        String message = rowException.getMessage();
        assertNotNull(message);
        assertTrue(message.contains("ColumnX"), "Message should contain column name");
        assertTrue(message.contains("fieldY"), "Message should contain field name");
        assertTrue(message.contains("7"), "Message should