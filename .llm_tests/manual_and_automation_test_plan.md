# Test Plan: Poiji Java Migration Project

---

## 1. Unit Test Inventory

### 1.1 Annotation Classes

| Class | Method/Element | Assertions |
|---|---|---|
| `DisableCellFormatXLS` | `value()` default | Assert default returns `true` |
| `DisableCellFormatXLS` | Retention policy | Assert `@Retention(RUNTIME)` is present via reflection |
| `DisableCellFormatXLS` | Target | Assert `@Target(FIELD)` is present via reflection |
| `ExcelCell` | `value()` | Assert column index is correctly stored and retrieved |
| `ExcelCell` | `mandatoryHeader()` default | Assert default returns `false` |
| `ExcelCell` | `mandatoryCell()` default | Assert default returns `false` |
| `ExcelCell` | Retention policy | Assert `@Retention(RUNTIME)` is present via reflection |
| `ExcelCell` | Target | Assert `@Target(FIELD)` is present via reflection |

```java
// Example Unit Test Skeleton
@Test
void testDisableCellFormatXLSDefaultValue() {
    DisableCellFormatXLS annotation = SampleField.class
        .getDeclaredField("testField")
        .getAnnotation(DisableCellFormatXLS.class);
    assertTrue(annotation.value());
}

@Test
void testExcelCellDefaults() {
    ExcelCell annotation = SampleField.class
        .getDeclaredField("excelField")
        .getAnnotation(ExcelCell.class);
    assertEquals(0, annotation.value());
    assertFalse(annotation.mandatoryHeader());
    assertFalse(annotation.mandatoryCell());
}
```

---

### 1.2 Core Binding Classes (`com.poiji.bind`)

| Class/Function | What to Assert |
|---|---|
| `Poiji.fromExcel(File, Class)` | Returns non-null list; list size matches row count |
| `Poiji.fromExcel(InputStream, PoijiExcelType, Class)` | Correct deserialization from stream |
| `Poiji.fromExcel(File, Class, PoijiOptions)` | Options (e.g., skip rows) are respected |
| Cell-to-field mapping | `@ExcelCell(index)` maps to correct POJO field |
| Mandatory header enforcement | Throws exception when `mandatoryHeader=true` and header missing |
| Mandatory cell enforcement | Throws exception when `mandatoryCell=true` and cell is empty |
| `DisableCellFormatXLS` behavior | XLS cell format is ignored when annotation is present |

---

### 1.3 Configuration & Options (`com.poiji.config`, `com.poiji.option`)

| Class/Function | What to Assert |
|---|---|
| `PoijiOptions.Builder` | All builder methods return non-null options object |
| `PoijiOptions.sheetIndex()` | Correct sheet index is applied during parsing |
| `PoijiOptions.headerStart()` | Header row offset is respected |
| `PoijiOptions.skip()` | Correct number of rows are skipped |
| `PoijiOptions.password()` | Password-protected file is opened successfully |

---

### 1.4 Exception Classes (`com.poiji.exception`)

| Class | What to Assert |
|---|---|
| `PoijiException` | Thrown with correct message on invalid file |
| `InvalidExcelFileExtension` | Thrown when unsupported file type is provided |
| `IllegalCastException` | Thrown when cell value cannot be cast to field type |

---

### 1.5 Parser & Utility (`com.poiji.parser`, `com.poiji.util`)

| Class/Function | What to Assert |
|---|---|
| `Casting` utility | Correct cast from String → Integer, Double, Boolean, Date |
| `Casting` utility | Returns null/default on empty cell value |
| `PoijiNumberFormat` | Number format patterns are applied correctly |
| Sheet parser | Handles empty sheets without throwing exceptions |
| Sheet parser | Handles merged cells gracefully |

---

## 2. Automated Test Plan

### 2.1 Integration Tests

| Test ID | Scenario | Input | Expected Result |
|---|---|---|---|
| INT-01 | Parse `.xlsx` file | Valid `.xlsx` with headers | List of POJOs populated correctly |
| INT-02 | Parse `.xls` file | Valid `.xls` with headers | List of POJOs populated correctly |
| INT-03 | Parse from InputStream | `.xlsx` as stream | Same result as file-based parsing |
| INT-04 | Multi-sheet workbook | Workbook with 3 sheets | Only targeted sheet is parsed |
| INT-05 | Password-protected file | Encrypted `.xlsx` | File opened and parsed after password supplied |
| INT-06 | Large file performance | 10,000-row `.xlsx` | Completes within acceptable threshold (e.g., < 5s) |
| INT-07 | Empty file | Zero-row `.xlsx` | Returns empty list, no exception |
| INT-08 | Missing mandatory header | `.xlsx` missing required column | `PoijiException` thrown |
| INT-09 | Type mismatch | String in numeric column | `IllegalCastException` thrown |
| INT-10 | Module path resolution | Run on Java 11+ with module-info | All exports resolve; no `InaccessibleObjectException` |

---

### 2.2 Regression Suite

```
regression/
├── AnnotationRetentionTests.java
├── ExcelCellMappingTests.java
├── DisableCellFormatXLSTests.java
├── PoijiOptionsBuilderTests.java
├── XlsxParsingRegressionTests.java
├── XlsParsingRegressionTests.java
├── ExceptionHandlingTests.java
├── CastingUtilityTests.java
└── ModuleSystemCompatibilityTests.java
```

**Regression