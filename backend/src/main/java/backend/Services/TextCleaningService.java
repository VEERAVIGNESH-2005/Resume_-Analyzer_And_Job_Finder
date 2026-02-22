package backend.Services;

import org.springframework.stereotype.Service;

@Service
public class TextCleaningService {

    public String cleanText(String rawText) {

        if (rawText == null || rawText.isEmpty()) {
            return "";
        }

        // 1. Normalize line breaks
        String cleaned = rawText.replaceAll("\\r\\n", "\n");

        // 2. Remove extra spaces
        cleaned = cleaned.replaceAll("[ \\t]+", " ");

        // 3. Remove multiple empty lines
        cleaned = cleaned.replaceAll("\\n{3,}", "\n\n");

        // 4. Trim leading & trailing spaces
        cleaned = cleaned.trim();

        return cleaned;
    }
}

