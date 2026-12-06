# Lossless Text Compressor & Decompressor

A modular Java command-line tool that compresses raw text files using Run-Length Encoding (RLE) with digit/backslash escaping and decompresses them back to the exact original text with zero data loss.

## Project videos
[Video Walkthrough (Demo)](https://youtu.be/QHxq4fzVSLY)
[ **Video Walkthrough (Demo)](https://youtu.be/TtQQqU0M7gU)
[* **Video Walkthrough (Demo)](https://youtu.be/hDZ8kqomgOo)
[* **Video Walkthrough (Demo)](https://youtu.be/R-OB0oPehiw)
---
### 📂 How to View the Presentation
Since presentation files (.pptx or .pdf) on GitHub may not display correctly with a direct click, please follow these steps to view them properly:
1. Navigate to the presentation file in the repository.
2. Click on the file name to open its preview page.
3. In the upper right corner above the file view, click the **«Download»** button (or **«View raw»** if the file opens as text).
4. Open the downloaded file locally on your computer (using Microsoft PowerPoint, Google Slides, or any compatible viewer).
## Overview

### Design
The application is structured into **12 modular functions** inside `TextCompressor.java` to separate file I/O, compression/decompression logic, escaping, and reporting:
* **CLI Menu (`printMenu`, `main`):** Allows the user to run default file paths (`raw_input.txt`, `compressed.txt`, `restored.txt`) or specify custom file paths.
* **Compression (`compress`, `countConsecutive`, `escapeChar`):** Traverses the input string, counts consecutive identical characters, and formats them as `<count><character>`.
* **Decompression (`decompress`, `appendRepeated`):** Parses multi-digit counts, handles escaped characters, and reconstructs the original text.
* **Statistics & Reporting (`calculateSpaceSavedPercent`, `generateReport`):** Calculates space saved, percentage, and warns the user if compression expands the file size.

### Challenges
1. **Digit & Backslash Ambiguity:** Since counts are represented as numbers, literal digits (`0–9`) in the original text could be confused with run counts during decompression. This was solved by escaping all literal digits and backslashes (`\`) with a leading backslash.
2. **Corrupted File Detection:** Invalid compressed strings (e.g., letters without a preceding count like `"ABC"`, or trailing incomplete counts like `"5A3"`) could cause crashes. Added strict validation in `decompress()` to throw clear `IllegalArgumentException` messages.

### Future Improvements
* Add support for binary/file-stream buffering (`BufferedReader`/`BufferedWriter`) to handle very large files without loading the entire file into memory.
* Implement Huffman Coding or LZ77 as an optional mode for text with low character repetition.

---

## Algorithms & Data Structures
* **Run-Length Encoding (RLE):** $O(N)$ time complexity, where $N$ is the length of the input string. Each character is visited once during compression and decompression.
* **`StringBuilder`:** Used instead of `String` concatenation inside loops to ensure $O(N)$ memory/time efficiency and avoid creating unnecessary immutable string objects.
* **`java.nio.file.Files`:** Used for clean, reliable reading and writing of UTF-8 text files.

---

## How to Run
1. Compile the program:
   ```bash
   javac TextCompressor.java
   ```
2. Run the program:
   ```bash
   java TextCompressor
   ```
3. Follow the on-screen menu to compress or decompress files.

---

## Screenshots
* **Compression Mode & Report:**
* 
  <img width="361" height="167" alt="image" src="https://github.com/user-attachments/assets/01ac1c58-a91d-4ff5-aece-d2f1c5f2d9dd" />

* **Decompression & Error Handling:**
<img width="464" height="113" alt="image" src="https://github.com/user-attachments/assets/1e5cdc96-5f59-4d94-84b4-db12c77e6fc9" />

