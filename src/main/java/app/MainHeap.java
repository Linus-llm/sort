package app;

import java.io.IOException;
import java.util.StringJoiner;

public class MainHeap {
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

        System.out.println("Blandet rækkefølge");
        StringJoiner trin = new StringJoiner(",\n", "[\n", "\n]");
        heapSort(spilMixed, trin);
        for (Spil spil : spilMixed) {
            System.out.println(spil.getTitle() + " " + spil.getRating());
        }

        System.out.println("\nAllerede sorteret");
        heapSort(spilAlreadySorted);
        for (Spil spil : spilAlreadySorted) {
            System.out.println(spil.getTitle() + " " + spil.getRating());
        }

        System.out.println("\nOmvendt sorteret");
        heapSort(spilReverseSorted);
        for (Spil spil : spilReverseSorted) {
            System.out.println(spil.getTitle() + " " + spil.getRating());
        }
        SortVisualization.write("heap-sort", trin);
    }

    private static void heapSort(Spil[] array){
        heapSort(array, null);
    }

    private static void heapSort(Spil[] array, StringJoiner trin) {
        tilføjTrin(trin, "start", array, array.length, -1, -1);
        bygMaxHeap(array, trin);
        tilføjTrin(trin, "heap", array, array.length, -1, -1);
        for (int slut = array.length - 1; slut > 0; slut--) {
            tilføjTrin(trin, "rodByttes", array, slut + 1, 0, slut);
            Spil midlertidigtSpil = array[0];
            array[0] = array[slut];
            array[slut] = midlertidigtSpil;
            tilføjTrin(trin, "placeret", array, slut, 0, slut);

            moveDown(array, 0, slut, trin);
            if (slut > 1) {
                tilføjTrin(trin, "gendannet", array, slut, -1, -1);
            }
        }
        tilføjTrin(trin, "slut", array, 0, -1, -1);
    }

    private static void moveDown(Spil[] array, int forælder, int heapStørrelse, StringJoiner trin) {
        while (true) {
            //finde børn
            int største = forælder;
            int venstre = 2 * forælder + 1;
            int højre = 2 * forælder + 2;

            if (venstre < heapStørrelse
                    && array[venstre].getRating() > array[største].getRating()) {
                største = venstre;
            }

            if (højre < heapStørrelse
                    && array[højre].getRating() > array[største].getRating()) {
                største = højre;
            }

            if (venstre < heapStørrelse) {
                tilføjTrin(trin, "tjek", array, heapStørrelse, forælder, største);
            }
            if (største == forælder) {
                return;
            }

            Spil midlertidigtSpil = array[forælder];
            array[forælder] = array[største];
            array[største] = midlertidigtSpil;
            tilføjTrin(trin, "flytNed", array, heapStørrelse, forælder, største);

            forælder = største;
        }
    }
    private static void bygMaxHeap(Spil[] array, StringJoiner trin) {
        int heapStørrelse = array.length;
        //finde forældre
        int sidsteForælder = heapStørrelse / 2 - 1;

        for (int forælder = sidsteForælder; forælder >= 0; forælder--) {
            moveDown(array, forælder, heapStørrelse, trin);
        }
    }

    private static void tilføjTrin(StringJoiner trin, String fase, Spil[] array,
                                  int heapStørrelse, int første, int anden) {
        if (trin != null) {
            trin.add("{\"fase\":\"" + fase + "\",\"size\":" + heapStørrelse
                    + ",\"first\":" + første + ",\"second\":" + anden
                    + ",\"games\":" + SortVisualization.gamesJson(array, array.length) + "}");
        }
    }
}
