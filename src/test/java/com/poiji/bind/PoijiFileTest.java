package com.poiji.bind;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiFileTest {

    @TempDir
    Path tempDir;

    private File testFile;

    @BeforeEach
    void setUp() {
        testFile = tempDir.resolve("test.xlsx").toFile();
    }

    @Test
    void testFileReturnsExactSameInstance() {
        PoijiFile<File> poijiFile = new PoijiFile<>(testFile);
        File result = poijiFile.file();
        assertSame(testFile, result, "file() should return the exact same instance passed to constructor");
    }

    @Test
    void testFileReturnsCorrectFile() {
        File specificFile = tempDir.resolve("specific.xlsx").toFile();
        PoijiFile<File> poijiFile = new PoijiFile<>(specificFile);
        File result = poijiFile.file();
        assertEquals(specificFile.getAbsolutePath(), result.getAbsolutePath(),
                "file() should return the file with the same absolute path");
    }

    @Test
    void testFileWithNullReturnsNull() {
        PoijiFile<File> poijiFile = new PoijiFile<>(null);
        File result = poijiFile.file();
        assertNull(result, "file() should return null when constructed with null");
    }

    @Test
    void testFileWithSubclassOfFile() {
        File subFile = new File(tempDir.toFile(), "subclass.xlsx") {
            @Override
            public String getName() {
                return "subclass.xlsx";
            }
        };
        PoijiFile<File> poijiFile = new PoijiFile<>(subFile);
        File result = poijiFile.file();
        assertSame(subFile, result, "file() should return the exact subclass instance");
        assertEquals("subclass.xlsx", result.getName());
    }

    @Test
    void testFileReturnValueIsNotMutated() {
        PoijiFile<File> poijiFile = new PoijiFile<>(testFile);
        File firstCall = poijiFile.file();
        File secondCall = poijiFile.file();
        assertSame(firstCall, secondCall, "Multiple calls to file() should return the same instance");
    }

    @Test
    void testFileWithDifferentFilePaths() {
        File fileA = tempDir.resolve("fileA.xlsx").toFile();
        File fileB = tempDir.resolve("fileB.xlsx").toFile();

        PoijiFile<File> poijiFileA = new PoijiFile<>(fileA);
        PoijiFile<File> poijiFileB = new PoijiFile<>(fileB);

        assertNotEquals(poijiFileA.file().getAbsolutePath(), poijiFileB.file().getAbsolutePath(),
                "Different PoijiFile instances should return different files");
        assertEquals(fileA.getAbsolutePath(), poijiFileA.file().getAbsolutePath());
        assertEquals(fileB.getAbsolutePath(), poijiFileB.file().getAbsolutePath());
    }

    @Test
    void testFileNameIsPreserved() {
        File namedFile = tempDir.resolve("myWorkbook.xlsx").toFile();
        PoijiFile<File> poijiFile = new PoijiFile<>(namedFile);
        assertEquals("myWorkbook.xlsx", poijiFile.file().getName(),
                "file() should preserve the original file name");
    }

    @Test
    void testFileParentPathIsPreserved() {
        File namedFile = tempDir.resolve("data.xlsx").toFile();
        PoijiFile<File> poijiFile = new PoijiFile<>(namedFile);
        assertEquals(tempDir.toFile().getAbsolutePath(), poijiFile.file().getParentFile().getAbsolutePath(),
                "file() should preserve the parent directory path");
    }

    @Test
    void testFileWithAbsolutePath() {
        File absoluteFile = tempDir.resolve("absolute.xlsx").toFile();
        assertTrue(absoluteFile.isAbsolute(), "Test file should have absolute path");
        PoijiFile<File> poijiFile = new PoijiFile<>(absoluteFile);
        assertTrue(poijiFile.file().isAbsolute(), "Returned file should still have absolute path");
        assertEquals(absoluteFile.getAbsolutePath(), poijiFile.file().getAbsolutePath());
    }
}