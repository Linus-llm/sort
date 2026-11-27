package app;

import java.io.IOException;
import java.util.Random;
import java.util.StringJoiner;

public class MainQuick {
    static int swaps = 0;
    static int comparisons = 0;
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
        trin.add("{\"fase\":\"start\",\"spil\":" + SortVisualization.gamesJson(spilMixed, spilMixed.length) + "}");
        quickSort(spilMixed, false, trin, 0);
        trin.add("{\"fase\":\"slut\",\"spil\":" + SortVisualization.gamesJson(spilMixed, spilMixed.length) + "}");
        for (Spil s : spilMixed){
            System.out.println(s.getTitle() + " " + s.getRating());
        }
        System.out.println("comparisons: "+comparisons + " swaps: "+ swaps);
        swaps = 0;
        comparisons = 0;

        System.out.println("\nAllerede sorteret");
        quickSort(spilAlreadySorted, false);
        for (Spil s : spilAlreadySorted){
            System.out.println(s.getTitle() + " " + s.getRating());
        }
        System.out.println("comparisons: "+comparisons + " swaps: "+ swaps);
        swaps = 0;
        comparisons = 0;

        System.out.println("\nOmvendt sorteret");
        quickSort(spilReverseSorted, false);
        for (Spil s : spilReverseSorted){
            System.out.println(s.getTitle() + " " + s.getRating());
        }
        System.out.println("comparisons: "+comparisons + " swaps: "+ swaps);

        int antalSpil = 1000;
        Spil[] stortSorteret = new Spil[antalSpil];
        Spil[] stortSorteretMedMidterstePivot = new Spil[antalSpil];
        Spil[] stortBlandet = new Spil[antalSpil];
        for (int indeks = 0; indeks < antalSpil; indeks++) {
            double bedømmelse = 1.0 + 4.0 * indeks / (antalSpil - 1);
            Spil spil = new Spil(bedømmelse, "Spil " + (indeks + 1));
            stortSorteret[indeks] = spil;
            stortSorteretMedMidterstePivot[indeks] = spil;
            stortBlandet[indeks] = spil;
        }
        //shuffler spil i mixed
        Random random = new Random(42);
        for (int indeks = stortBlandet.length - 1; indeks > 0; indeks--) {
            int andetIndeks = random.nextInt(indeks + 1);
            Spil midlertidigtSpil = stortBlandet[indeks];
            stortBlandet[indeks] = stortBlandet[andetIndeks];
            stortBlandet[andetIndeks] = midlertidigtSpil;
        }

        swaps = 0;
        comparisons = 0;
        quickSort(stortSorteret, false);
        System.out.println("\nSorteret datasæt (" + antalSpil + " spil), sidste pivot: "
                + comparisons + " sammenligninger");

        swaps = 0;
        comparisons = 0;
        quickSort(stortSorteretMedMidterstePivot, true);
        System.out.println("Sorteret datasæt (" + antalSpil + " spil), midterste pivot: "
                + comparisons + " sammenligninger");

        swaps = 0;
        comparisons = 0;
        quickSort(stortBlandet, false);
        System.out.println("Blandet datasæt (" + antalSpil + " spil): " + comparisons + " sammenligninger");
    //som det kan ses i konsollen, når pivot altid er det bagerste vil der være risiko, hvis det også er det største element
        //Når det er det største element hvilket det er når det er sorteret, så bliver tidskompleksiteten O(n^2)

        SortVisualization.write("quick-sort", trin);
    }

    private static void quickSort(Spil[] array, boolean brugMidterstePivot){
        quickSort(array, brugMidterstePivot, null, 0);
    }

    private static void quickSort(Spil[] array, boolean brugMidterstePivot, StringJoiner trin, int start){
        int pivot = array.length-1;
        Spil temp;
        int i = -1;
        int j;

        if(array.length<=1){
            return;
        }
        if (brugMidterstePivot) {
            int midtersteIndeks = array.length / 2;
            temp = array[midtersteIndeks];
            array[midtersteIndeks] = array[pivot];
            array[pivot] = temp;
        }
        for(j = 0; j < array.length-1; j++){
            comparisons++;
            if(array[j].getRating() < array[pivot].getRating()){
                swaps++;
                i++;
                temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        //to make sure pivot is in correct place
        i++;
        temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        // creation of left and right array based on position of pivot
        Spil[] left = new Spil[i];
        Spil[] right = new Spil[array.length - i - 1];
        //fill left array
        for (int x = 0; x < left.length; x++) {
            left[x] = array[x];
        }
        //fill the right array
        for (int y = 0; y < right.length; y++) {
            right[y] = array[i + 1 + y];
        }
        if (trin != null) {
            trin.add("{\"fase\":\"opdeling\",\"start\":" + start
                    + ",\"pivotValg\":\"" + (brugMidterstePivot ? "midterste" : "sidste") + "\""
                    + ",\"spil\":" + SortVisualization.gamesJson(array, array.length)
                    + ",\"venstre\":" + SortVisualization.gamesJson(left, left.length)
                    + ",\"højre\":" + SortVisualization.gamesJson(right, right.length) + "}");
        }
        //de rekursive kald
        quickSort(left, brugMidterstePivot, trin, start);
        quickSort(right, brugMidterstePivot, trin, start + i + 1);
        //kopiering til originalt array
        for(int l = 0; l < left.length; l++){
            array[l] = left[l];
        }
        for(int r = 0; r < right.length; r++){
            array[i + 1 + r] = right[r];
        }
    }
}
