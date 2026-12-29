package app;
import java.util.*;
import java.util.regex.*;

public class Validator {
    public record Item(String topic, String text, String status, String quote, int start) {}
    static final Pattern VAGUE = Pattern.compile("\\b(modern|simple|asap|quickly|soon|nice|clean|professional|user[- ]friendly)\\b", Pattern.CASE_INSENSITIVE);
    static final String[][] CHECKLIST = {
        {"deadline", "What exact date do you need this by?"},
        {"pages", "Which pages or screens are needed?"},
        {"features", "What must users be able to do?"},
        {"content", "Who will provide the text and images, and by when?"},
        {"definition_of_done", "How will we agree that the work is complete?"}};

    public static List<Item> validate(String request, List<Item> raw) {
        List<Item> out = new ArrayList<>();
        for (Item i : raw) {
            String quote = i.quote() == null ? "" : i.quote().trim();
            int start = find(request, quote);
            String status = "Confirmed".equals(i.status()) ? "Confirmed" : "Unclear";
            if (start < 0) out.add(new Item(i.topic(), "To check: " + i.text(), "Missing", "", -1));
            else {
                if (VAGUE.matcher(i.text()).find()) status = "Unclear";
                out.add(new Item(i.topic(), i.text(), status, request.substring(start, start + quote.length()), start));
            }
        }
        Matcher m = VAGUE.matcher(request);
        while (m.find())
            out.add(new Item("other", "Define \"" + m.group() + "\"", "Unclear", m.group(), m.start()));
        for (String[] c : CHECKLIST)
            if (out.stream().noneMatch(i -> c[0].equals(i.topic()) && i.start() >= 0))
                out.add(new Item(c[0], c[1], "Missing", "", -1));
        return out;
    }

    static int find(String text, String quote) {
        if (quote.isEmpty()) return -1;
        for (int i = 0; i + quote.length() <= text.length(); i++)
            if (text.regionMatches(true, i, quote, 0, quote.length())) return i;
        return -1;
    }
}
