package com.ia;

public class Main {

    public static void main(String[] args) {


        String[] titles = {
                "Fahrenheit 451",
                "Brave New World",
                "The Catcher in the Rye",
                "Harry Potter",
                "The Hobbit"
        };

        String[] authors = {
                "Ray Bradbury",
                "Aldous Huxley",
                "J.D. Salinger",
                "J.K. Rowling",
                "J.R.R. Tolkien"
        };

        int[] years = {
                1953,
                1932,
                1951,
                1997,
                1937
        };

        // Filter
        int count = countOldBooks(years);
        String[] fTitles = new String[count];
        String[] fAuthors = new String[count];
        int[] fYears = new int[count];

        filterBooks(titles, authors, years, fTitles, fAuthors, fYears);

        // Sort
        selectionSort(fTitles, fAuthors, fYears);

        // Result
        printBooks(fTitles, fAuthors, fYears);
    }

    // Coun books < 1991
    public static int countOldBooks(int[] years) {
        int c = 0;
        for (int y : years) {
            if (y < 1991) c++;
        }
        return c;
    }

    // filter books
    public static void filterBooks(String[] t, String[] a, int[] y,
                                   String[] ft, String[] fa, int[] fy) {

        int index = 0;
        for (int i = 0; i < y.length; i++) {
            if (y[i] < 1991) {
                ft[index] = t[i];
                fa[index] = a[i];
                fy[index] = y[i];
                index++;
            }
        }
    }

    // Selection Sort by title
    public static void selectionSort(String[] t, String[] a, int[] y) {

        for (int i = 0; i < t.length - 1; i++) {
            int min = i;

            for (int j = i + 1; j < t.length; j++) {
                if (t[j].compareToIgnoreCase(t[min]) < 0) {
                    min = j;
                }
            }

            // swap
            swap(t, i, min);
            swap(a, i, min);
            swap(y, i, min);
        }
    }

    // String swap
    public static void swap(String[] arr, int i, int j) {
        String temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // int swap
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Print
    public static void printBooks(String[] t, String[] a, int[] y) {
        for (int i = 0; i < t.length; i++) {
            System.out.println(t[i] + " – " + a[i] + " – " + y[i]);
        }
    }
}
