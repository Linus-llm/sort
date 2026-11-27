package app;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.StringJoiner;

final class SortVisualization {
    private SortVisualization() {}

    static void write(String name, StringJoiner frames) throws IOException {
        String resource = "/" + name + "-template.txt";
        String template;
        try (var input = SortVisualization.class.getResourceAsStream(resource)) {
            if (input == null) {
                throw new IOException("Mangler " + resource + " i programmets ressourcer");
            }
            template = new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
        Path output = Path.of("target", name + ".html");
        Files.createDirectories(output.getParent());
        Files.writeString(output, template.replace("<!-- SORT_DATA -->", frames.toString()));
        System.out.println("\nÅbn visualiseringen i din browser: " + output.toUri());
    }

    static String gamesJson(Spil[] array, int length) {
        StringJoiner games = new StringJoiner(",", "[", "]");
        for (int i = 0; i < length; i++) {
            Spil game = array[i];
            games.add("{\"title\":" + jsonString(game.getTitle())
                    + ",\"rating\":" + game.getRating() + "}");
        }
        return games.toString();
    }

    private static String jsonString(String value) {
        StringBuilder result = new StringBuilder("\"");
        for (char character : value.toCharArray()) {
            // Escape '<' so a title cannot close the HTML script element.
            if (character < ' ' || character == '<' || character == '"' || character == '\\') {
                result.append(String.format("\\u%04x", (int) character));
            } else {
                result.append(character);
            }
        }
        return result.append('"').toString();
    }
}
