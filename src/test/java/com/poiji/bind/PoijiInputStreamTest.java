package com.poiji.bind;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiInputStreamTest {

    private ByteArrayInputStream byteArrayInputStream;

    @BeforeEach
    void setUp() {
        byteArrayInputStream = new ByteArrayInputStream(new byte[]{1, 2, 3});
    }

    @Test
    void testStreamReturnsNonNullInputStream() {
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertNotNull(result);
    }

    @Test
    void testStreamReturnsSameInstanceAsProvided() {
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertSame(byteArrayInputStream, result);
    }

    @Test
    void testStreamWithEmptyByteArrayInputStream() {
        ByteArrayInputStream emptyStream = new ByteArrayInputStream(new byte[0]);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(emptyStream);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertSame(emptyStream, result);
        assertEquals(0, result.available());
    }

    @Test
    void testStreamWithNonEmptyByteArrayInputStreamHasCorrectAvailableBytes() {
        byte[] data = new byte[]{10, 20, 30, 40, 50};
        ByteArrayInputStream inputStream = new ByteArrayInputStream(data);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(inputStream);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertEquals(5, result.available());
    }

    @Test
    void testStreamReturnedInstanceIsReadable() throws Exception {
        byte[] data = new byte[]{7, 8, 9};
        ByteArrayInputStream inputStream = new ByteArrayInputStream(data);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(inputStream);
        InputStream result = poijiInputStream.stream();
        assertEquals(7, result.read());
        assertEquals(8, result.read());
        assertEquals(9, result.read());
        assertEquals(-1, result.read());
    }

    @Test
    void testStreamCalledMultipleTimesReturnsSameInstance() {
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);
        ByteArrayInputStream first = poijiInputStream.stream();
        ByteArrayInputStream second = poijiInputStream.stream();
        assertSame(first, second);
    }

    @Test
    void testStreamWithNullInputStream() {
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(null);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertNull(result);
    }

    @Test
    void testStreamTypeIsInputStream() {
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertTrue(result instanceof InputStream);
    }

    @Test
    void testStreamWithLargeByteArray() {
        byte[] largeData = new byte[1024];
        for (int i = 0; i < largeData.length; i++) {
            largeData[i] = (byte) (i % 256);
        }
        ByteArrayInputStream largeStream = new ByteArrayInputStream(largeData);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(largeStream);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertSame(largeStream, result);
        assertEquals(1024, result.available());
    }

    @Test
    void testStreamWithSingleByteInputStream() throws Exception {
        byte[] singleByte = new byte[]{42};
        ByteArrayInputStream singleByteStream = new ByteArrayInputStream(singleByte);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(singleByteStream);
        ByteArrayInputStream result = poijiInputStream.stream();
        assertEquals(1, result.available());
        assertEquals(42, result.read());
        assertEquals(0, result.available());
    }
}