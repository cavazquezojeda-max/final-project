package org.carlos.util;

public class Util {
    /**
     * Converts each word of a string to title case, words are separated by spaces
     * @param str the original string
     * @return the string in title case, or null if str is null
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String result = "";

        for (String word : str.split(" ")) {
            if (!word.isEmpty()) {
                result += word.substring(0, 1).toUpperCase()
                        + word.substring(1).toLowerCase() + " ";
            }
        }

        return result.strip();
    }
}
