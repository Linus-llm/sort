package app;

import java.io.IOException;
import java.util.StringJoiner;

public class MainBubble {

    public static void main(String[] args) throws IOException {
        Spil[] spilMixed = {
                new Spil(4.8, "RDR2"),
                new Spil(4.9, "GTA VI"),
                new Spil(4.7, "CYBERPUNK 2077"),
                new Spil(4.6, "DOOM ETERNAL"),
                new Spil(4.3, "CIVILIZATION 5"),
                new Spil(4.7, "MINECRAFT"),
                new Spil(4.5, "CALL OF DUTY MODERN WARFARE 2"),
                new Spil(4.6, "WORLD OF WARCRAFT"),
                new Spil(4.2, "SIMS 4"),
                new Spil(4.0, "LEAGUE OF LEGENDS")
        };
        Spil[] spilAlreadySorted = {
                new Spil(4.0, "LEAGUE OF LEGENDS"),
                new Spil(4.2, "SIMS 4"),
                new Spil(4.3, "CIVILIZATION 5"),
                new Spil(4.5, "CALL OF DUTY MODERN WARFARE 2"),
                new Spil(4.6, "DOOM ETERNAL"),
                new Spil(4.6, "WORLD OF WARCRAFT"),
                new Spil(4.7, "CYBERPUNK 2077"),
                new Spil(4.7, "MINECRAFT"),
                new Spil(4.8, "RDR2"),
                new Spil(4.9, "GTA VI")
        };
        Spil[] spilReverseSorted = {
                new Spil(4.9, "GTA VI"),
                new Spil(4.8, "RDR2"),
                new Spil(4.7, "MINECRAFT"),
                new Spil(4.7, "CYBERPUNK 2077"),
                new Spil(4.6, "WORLD OF WARCRAFT"),
                new Spil(4.6, "DOOM ETERNAL"),
                new Spil(4.5, "CALL OF DUTY MODERN WARFARE 2"),
                new Spil(4.3, "CIVILIZATION 5"),
                new Spil(4.2, "SIMS 4"),
                new Spil(4.0, "LEAGUE OF LEGENDS")
        };

        StringJoiner frames = new StringJoiner(",\n", "[\n", "\n]");
        addFrame(frames, spilMixed, 0, -1, false, spilMixed.length);
        System.out.println("Blandet rækkefølge");
        bubbleSort(spilMixed, frames);
        System.out.println("\nAllerede sorteret");
        bubbleSort(spilAlreadySorted, null);
        System.out.println("\nOmvendt sorteret");
        bubbleSort(spilReverseSorted, null);

        SortVisualization.write("bubble-sort", frames);
    }

    private static void bubbleSort(Spil[] array, StringJoiner frames) {
        int swaps = 0;
        int comparisons = 0;
        for (int i = 0; i < array.length - 1; i++) {
            int lastUnsorted = array.length - 1 - i;
            boolean swapped = false;
            for (int j = 0; j < lastUnsorted; j++) {
                comparisons++;
                Spil left = array[j];
                Spil right = array[j + 1];
                boolean shouldSwap = left.getRating() > right.getRating();
                if (shouldSwap) {
                    swaps++;
                    swapped = true;
                    array[j] = right;
                    array[j + 1] = left;
                }
                if (frames != null) {
                    addFrame(frames, array, i + 1, j, shouldSwap, lastUnsorted + 1);
                }
            }
            if (frames != null) {
                int sortedFrom = !swapped || lastUnsorted == 1 ? 0 : lastUnsorted;
                addFrame(frames, array, i + 1, -1, swapped, sortedFrom);
            }
            if (!swapped) {
                break;
            }
        }
        System.out.println("Ombytninger i alt: " + swaps + ", sammenligninger i alt: " + comparisons);
    }

    private static void addFrame(StringJoiner frames, Spil[] array, int pass, int pair,
                                 boolean swapped, int sortedFrom) {
        frames.add("{\"pass\":" + pass + ",\"pair\":" + pair + ",\"swapped\":" + swapped
                + ",\"sortedFrom\":" + sortedFrom
                + ",\"games\":" + SortVisualization.gamesJson(array, array.length) + "}");
    }
}
