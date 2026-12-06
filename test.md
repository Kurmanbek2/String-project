# Test Cases for Text Compressor & Decompressor

Create a `tests/` folder in your repository and save each input/output pair into separate `.txt` files as listed below.

---

### Test 1: Standard Repeated Letters
* **`test1_in.txt`**
  ```text
  AAAAABBBCCDAA
  ```
* **`test1_out.txt`**
  ```text
  5A3B2C1D2A
  ```

### Test 2: Multi-Digit Counts (>9)
* **`test2_in.txt`**
  ```text
  WWWWWWWWWWWWBWWWWWWWWWWWWBBB
  ```
* **`test2_out.txt`**
  ```text
  12W1B12W3B
  ```

### Test 3: Digits in Text (Escaping)
* **`test3_in.txt`**
  ```text
  Room 1000
  ```
* **`test3_out.txt`**
  ```text
  1R2o1m1 1\13\0
  ```

### Test 4: Backslashes in Text (Escaping)
* **`test4_in.txt`**
  ```text
  C:\Users\1
  ```
* **`test4_out.txt`**
  ```text
  1C1:1\\1U1s1e1r1s1\\1\1
  ```

### Test 5: No Repeated Characters (Size Expansion Warning)
* **`test5_in.txt`**
  ```text
  abcdef
  ```
* **`test5_out.txt`**
  ```text
  1a1b1c1d1e1f
  ```
  *(Expected Console Status: `WARNING: Compression expanded file size!`)*

### Test 6: Multi-Line Text (Newlines)
* **`test6_in.txt`**
  ```text
  AAA
  BBB
  ```
* **`test6_out.txt`**
  ```text
  3A1
  3B
  ```
  *(Note: The newline character `\n` is counted as `1` followed by a literal newline.)*

### Test 7: Empty File
* **`test7_in.txt`**
  *(completely empty file)*
* **`test7_out.txt`**
  *(completely empty file)*

### Test 8: Special Characters & Spaces
* **`test8_in.txt`**
  ```text
  !!!   @@@
  ```
* **`test8_out.txt`**
  ```text
  3!3 3@
  ```

### Test 9: Corrupted File — Missing Count (Decompression)
* **`test9_in.txt`**
  ```text
  ABC
  ```
* **`test9_out.txt`**
  ```text
  CORRUPTED FILE ERROR: Missing run count before character 'A' at index 0
  ```

### Test 10: Corrupted File — Trailing Incomplete Count (Decompression)
* **`test10_in.txt`**
  ```text
  5A3
  ```
* **`test10_out.txt`**
  ```text
  CORRUPTED FILE ERROR: Trailing incomplete count '3' with no character.
  ```