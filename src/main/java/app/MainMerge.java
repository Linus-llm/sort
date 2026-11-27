package app;

import java.io.IOException;
import java.util.StringJoiner;

public class MainMerge {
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
        System.out.println("Blandet rækkefølge");
        int comparisons = mergeSort(spilMixed, frames, 0);
        for(int i = 0; i < spilMixed.length; i++){
            System.out.println(spilMixed[i].getTitle() + " " + spilMixed[i].getRating());
        }
        System.out.println("antal sammenligninger: "+ comparisons);
        System.out.println("\nAllerede sorteret");
        comparisons = mergeSort(spilAlreadySorted, null, 0);
        for(int i = 0; i < spilAlreadySorted.length; i++){
            System.out.println(spilAlreadySorted[i].getTitle() + " " + spilAlreadySorted[i].getRating());
        }
        System.out.println("antal sammenligninger: "+ comparisons);

        System.out.println("\nOmvendt sorteret");
        comparisons = mergeSort(spilReverseSorted, null, 0);
        for(int i = 0; i < spilReverseSorted.length; i++){
            System.out.println(spilReverseSorted[i].getTitle() + " " + spilReverseSorted[i].getRating());
        }
        System.out.println("antal sammenligninger: "+ comparisons);
        SortVisualization.write("merge-sort", frames);
    }
    private static int mergeSort(Spil[] array, StringJoiner frames, int start) {
        //base case
        if (array.length <= 1) {
            return 0;
        }
        //creation of left and right array
        int middle = array.length / 2;
        Spil[] leftArray = new Spil[middle];
        Spil[] rightArray = new Spil[array.length - middle];

        int l = 0;
        int r = 0;
        //filling left and right array
        for(; l < array.length; l++){
            if(l<middle){
                leftArray[l] = array[l];
            } else {
                rightArray[r] = array[l];
                r++;
            }
        }
        if (frames != null) {
            addFrame(frames, "split", start, leftArray, rightArray, 0, 0, "", array, 0);
        }
        //do the above recursively until base case is hit and we start to return and hit merge()
        int comparisons = mergeSort(leftArray, frames, start);
        comparisons += mergeSort(rightArray, frames, start + middle);
        return comparisons + merge(array, leftArray, rightArray, frames, start);
    }

    private static int merge(Spil[] array, Spil[] leftArray, Spil[] rightArray,
                              StringJoiner frames, int start) {

        int leftSize = leftArray.length;
        int rightSize = rightArray.length;
        int o = 0;
        int l = 0;
        int r = 0;
        int comparisons = 0;
        //so as long within bounds if left rating is less than right rating them copy that to the local original array
        //else its the right rating going to the original array
        while(l < leftSize && r< rightSize){
            comparisons++;
            //This makes it stable because if they have same rating the left array is able to get copied to the original array
            //And we keep the previous sorting
            if(leftArray[l].getRating()<=rightArray[r].getRating()){
                array[o] = leftArray[l];
                o++;
                if (frames != null) {
                    addFrame(frames, "merge", start, leftArray, rightArray, l, r, "left", array, o);
                }
                l++;
            } else {
                array[o] = rightArray[r];
                o++;
                if (frames != null) {
                    addFrame(frames, "merge", start, leftArray, rightArray, l, r, "right", array, o);
                }
                r++;
            }
        }
        //either the right or the left breaks the previous while and these make sure that the last element is copied
        while(l<leftSize){
            array[o] = leftArray[l];
            o++;
            if (frames != null) {
                addFrame(frames, "merge", start, leftArray, rightArray, l, r, "left", array, o);
            }
            l++;
        }
        while(r < rightSize){
            array[o] = rightArray[r];
            o++;
            if (frames != null) {
                addFrame(frames, "merge", start, leftArray, rightArray, l, r, "right", array, o);
            }
            r++;
        }
        return comparisons;
    }

    private static void addFrame(StringJoiner frames, String phase, int start,
                                 Spil[] left, Spil[] right, int l, int r,
                                 String picked, Spil[] output, int length) {
        frames.add("{\"phase\":\"" + phase + "\",\"start\":" + start
                + ",\"left\":" + SortVisualization.gamesJson(left, left.length)
                + ",\"right\":" + SortVisualization.gamesJson(right, right.length)
                + ",\"l\":" + l + ",\"r\":" + r + ",\"picked\":\"" + picked
                + "\",\"output\":" + SortVisualization.gamesJson(output, length) + "}");
    }
}
