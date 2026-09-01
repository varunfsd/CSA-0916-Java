package com.example.codetranslator.service;

import com.example.codetranslator.dto.CodeExampleDto;
import com.example.codetranslator.dto.LanguageDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LanguageConfigService {

    private final Map<String, LanguageDto> languages = new LinkedHashMap<>();
    private final Map<String, List<CodeExampleDto>> languageExamples = new LinkedHashMap<>();

    public LanguageConfigService() {
        initLanguages();
        initExamples();
    }

    private void initLanguages() {
        registerLanguage(new LanguageDto("english", "English (Text & Docs)", "txt", "plaintext", "🇬🇧"));
        registerLanguage(new LanguageDto("java", "Java", "java", "java", "☕"));
        registerLanguage(new LanguageDto("python", "Python", "py", "python", "🐍"));
        registerLanguage(new LanguageDto("c", "C", "c", "c", "⚡"));
        registerLanguage(new LanguageDto("cpp", "C++", "cpp", "cpp", "🚀"));
        registerLanguage(new LanguageDto("javascript", "JavaScript", "js", "javascript", "🌐"));
        registerLanguage(new LanguageDto("typescript", "TypeScript", "ts", "typescript", "📘"));
        registerLanguage(new LanguageDto("csharp", "C#", "cs", "csharp", "🎯"));
        registerLanguage(new LanguageDto("go", "Go", "go", "go", "🐹"));
        registerLanguage(new LanguageDto("rust", "Rust", "rs", "rust", "🦀"));
        registerLanguage(new LanguageDto("kotlin", "Kotlin", "kt", "kotlin", "💜"));
        registerLanguage(new LanguageDto("php", "PHP", "php", "php", "🐘"));
        registerLanguage(new LanguageDto("swift", "Swift", "swift", "swift", "🐦"));
    }

    private void registerLanguage(LanguageDto dto) {
        languages.put(dto.getId().toLowerCase(), dto);
    }

    public List<LanguageDto> getSupportedLanguages() {
        return new ArrayList<>(languages.values());
    }

    public boolean isSupported(String languageId) {
        return languageId != null && languages.containsKey(languageId.toLowerCase());
    }

    public Optional<LanguageDto> getLanguage(String languageId) {
        if (languageId == null) return Optional.empty();
        return Optional.ofNullable(languages.get(languageId.toLowerCase()));
    }

    public List<CodeExampleDto> getExamplesForLanguage(String languageId) {
        if (languageId == null) return Collections.emptyList();
        return languageExamples.getOrDefault(languageId.toLowerCase(), Collections.emptyList());
    }

    private void initExamples() {
        // English Text / Docs Examples
        List<CodeExampleDto> englishList = new ArrayList<>();
        englishList.add(new CodeExampleDto("tech_spec", "Technical Architecture Doc", "Sample technical documentation text", "english",
                "The authentication microservice validates JWT tokens via RSA-256 signatures.\nContact the dev team at support@example.com or visit https://api.example.com/docs.\nKey features:\n- Low latency token verification\n- Redis token revocation blacklist\n- OAuth2 multi-tenant support"));
        englishList.add(new CodeExampleDto("code_comments", "Code with Comments", "Program code with natural comments", "english",
                "// Connect to database cluster\n// URL: postgresql://db.prod.internal:5432/orders\nfunction initializeConnection() {\n    const timeoutMs = 5000;\n    console.log(`Connecting to cluster with timeout ${timeoutMs}ms...`);\n}"));
        languageExamples.put("english", englishList);

        // Java Examples
        List<CodeExampleDto> javaList = new ArrayList<>();
        javaList.add(new CodeExampleDto("hello", "Hello World", "Prints a simple welcome message", "java",
                "public class Main {\n    public static void main(String[] args) {\n        System.out.println(\"Hello, AI Code Translator!\");\n    }\n}"));
        javaList.add(new CodeExampleDto("fibonacci", "Fibonacci", "Calculates the Nth Fibonacci number recursively", "java",
                "public class Main {\n    public static int fibonacci(int n) {\n        if (n <= 1) return n;\n        return fibonacci(n - 1) + fibonacci(n - 2);\n    }\n    public static void main(String[] args) {\n        System.out.println(\"Fibonacci(10) = \" + fibonacci(10));\n    }\n}"));
        javaList.add(new CodeExampleDto("palindrome", "Palindrome Check", "Checks if a given string is a palindrome", "java",
                "public class Main {\n    public static boolean isPalindrome(String str) {\n        String clean = str.replaceAll(\"[^a-zA-Z0-9]\", \"\").toLowerCase();\n        int left = 0, right = clean.length() - 1;\n        while (left < right) {\n            if (clean.charAt(left++) != clean.charAt(right--)) return false;\n        }\n        return true;\n    }\n    public static void main(String[] args) {\n        System.out.println(isPalindrome(\"A man, a plan, a canal: Panama\"));\n    }\n}"));
        javaList.add(new CodeExampleDto("binary_search", "Binary Search", "Searches for a target in a sorted integer array", "java",
                "public class Main {\n    public static int binarySearch(int[] arr, int target) {\n        int low = 0, high = arr.length - 1;\n        while (low <= high) {\n            int mid = low + (high - low) / 2;\n            if (arr[mid] == target) return mid;\n            if (arr[mid] < target) low = mid + 1;\n            else high = mid - 1;\n        }\n        return -1;\n    }\n}"));
        languageExamples.put("java", javaList);

        // Python Examples
        List<CodeExampleDto> pyList = new ArrayList<>();
        pyList.add(new CodeExampleDto("hello", "Hello World", "Prints welcome message", "python",
                "def main():\n    print(\"Hello, AI Code Translator!\")\n\nif __name__ == \"__main__\":\n    main()"));
        pyList.add(new CodeExampleDto("fibonacci", "Fibonacci", "Calculates Nth Fibonacci", "python",
                "def fibonacci(n: int) -> int:\n    if n <= 1:\n        return n\n    return fibonacci(n - 1) + fibonacci(n - 2)\n\nprint(f\"Fibonacci(10) = {fibonacci(10)}\")"));
        pyList.add(new CodeExampleDto("palindrome", "Palindrome Check", "Checks string palindrome", "python",
                "def is_palindrome(s: str) -> bool:\n    clean = ''.join(c.lower() for c in s if c.isalnum())\n    return clean == clean[::-1]\n\nprint(is_palindrome(\"A man, a plan, a canal: Panama\"))"));
        languageExamples.put("python", pyList);

        // JavaScript Examples
        List<CodeExampleDto> jsList = new ArrayList<>();
        jsList.add(new CodeExampleDto("hello", "Hello World", "Prints welcome message", "javascript",
                "function main() {\n  console.log(\"Hello, AI Code Translator!\");\n}\nmain();"));
        jsList.add(new CodeExampleDto("sorting", "Quick Sort", "Sorts an array using quicksort algorithm", "javascript",
                "function quickSort(arr) {\n  if (arr.length <= 1) return arr;\n  const pivot = arr[arr.length - 1];\n  const left = [];\n  const right = [];\n  for (let i = 0; i < arr.length - 1; i++) {\n    if (arr[i] < pivot) left.push(arr[i]);\n    else right.push(arr[i]);\n  }\n  return [...quickSort(left), pivot, ...quickSort(right)];\n}\nconsole.log(quickSort([5, 3, 8, 4, 2, 1, 9]));"));
        languageExamples.put("javascript", jsList);

        // C++ Examples
        List<CodeExampleDto> cppList = new ArrayList<>();
        cppList.add(new CodeExampleDto("hello", "Hello World", "Basic C++ program", "cpp",
                "#include <iostream>\n\nint main() {\n    std::cout << \"Hello, AI Code Translator!\" << std::endl;\n    return 0;\n}"));
        cppList.add(new CodeExampleDto("calculator", "Simple Calculator", "Basic math operations in C++", "cpp",
                "#include <iostream>\n\nint main() {\n    double a = 12.5, b = 4.0;\n    std::cout << \"Add: \" << (a + b) << std::endl;\n    std::cout << \"Multiply: \" << (a * b) << std::endl;\n    return 0;\n}"));
        languageExamples.put("cpp", cppList);
    }
}
