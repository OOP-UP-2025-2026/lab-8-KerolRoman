package ua.opnu;

import java.util.function.Predicate;
import java.util.Arrays;

public class Filter {

    public static <T> T[] filter(T[] INITIAL_ARRAY, Predicate<T> predicate) {

        T[] temp = (T[]) new Object[INITIAL_ARRAY.length];
        int count = 0;

        for (T element : INITIAL_ARRAY) {
            if (predicate.test(element)) {
                temp[count++] = element;
            }
        }

        return Arrays.copyOf(temp, count);
    }
}