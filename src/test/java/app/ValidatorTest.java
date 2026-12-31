package app;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidatorTest {
    private static final String REQUEST = "Build a modern website with a Contact Form quickly.";

    private Validator.Item first(String topic, String text, String quote) {
        var raw = new Validator.Item(topic, text, "Confirmed", quote, -1);
        return Validator.validate(REQUEST, List.of(raw)).get(0);
    }

    @Test
    void matchingQuoteStaysConfirmedWithOriginalCasing() {
        var item = first("features", "Contact form", "contact form");
        assertEquals("Confirmed", item.status());
        assertEquals("Contact Form", item.quote());
        assertEquals(REQUEST.indexOf("Contact Form"), item.start());
    }

    @Test
    void inventedQuoteIsNeverConfirmed() {
        var item = first("pages", "Login page", "login page");
        assertEquals("Missing", item.status());
        assertEquals(-1, item.start());
        assertTrue(item.text().startsWith("To check:"));
    }

    @Test
    void vagueItemIsDowngradedToUnclear() {
        assertEquals("Unclear", first("other", "Modern website", "modern website").status());
    }

    @Test
    void vagueWordsAreFlagged() {
        var quotes = Validator.validate(REQUEST, List.of()).stream().map(Validator.Item::quote).toList();
        assertTrue(quotes.contains("modern"));
        assertTrue(quotes.contains("quickly"));
    }

    @Test
    void uncoveredTopicsAreMissing() {
        var items = Validator.validate(REQUEST, List.of());
        for (String topic : List.of("deadline", "pages", "features", "content", "definition_of_done")) {
            assertTrue(items.stream().anyMatch(i -> i.topic().equals(topic) && i.status().equals("Missing")), topic);
        }
    }
}