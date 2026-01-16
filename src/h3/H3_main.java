package h3;

import java.util.Arrays;

public class H3_main {

    public static void main(String[] args) {
        int[] unsortiert = {12, 11, 13, 5, 6, 7, 3};
        int[] sortiert = mergeSort(unsortiert);
        System.out.println(Arrays.toString(sortiert));
    }

    public static int[] mergeSort(int[] array) {
        if (array.length <= 1) {
            return array;
        }

        int mitte = array.length / 2;
        int[] links = Arrays.copyOfRange(array, 0, mitte);
        int[] rechts = Arrays.copyOfRange(array, mitte, array.length);

        links = mergeSort(links);
        rechts = mergeSort(rechts);

        return merge(links, rechts);
    }

    private static int[] merge(int[] links, int[] rechts) {
        int[] ergebnis = new int[links.length + rechts.length];
        int i = 0, j = 0, k = 0;

        while (i < links.length && j < rechts.length) {
            if (links[i] <= rechts[j]) {
                ergebnis[k++] = links[i++];
            } else {
                ergebnis[k++] = rechts[j++];
            }
        }

        while (i < links.length) {
            ergebnis[k++] = links[i++];
        }

        while (j < rechts.length) {
            ergebnis[k++] = rechts[j++];
        }

        return ergebnis;
    }
}