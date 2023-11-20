package com.lipalater.loan.api.version;

import java.util.regex.Pattern;

class InnerUtils {

    private InnerUtils() {
        throw new IllegalStateException("Utility class");
    }

    private static final Pattern VERSION_NUMBER_PATTERN = Pattern.compile("^\\d+(\\.\\d+){0,2}$");

    /**
     * Check if version matches are composite (up to three versions)
     */
    public static void checkVersionNumber(String version, Object targetMethodOrType) {
        if (!matchVersionNumber(version)) {
            throw new IllegalArgumentException(String.format("Invalid version number: @ApiVersion(\"%s\") at %s", version, targetMethodOrType));
        }
    }

    /**
     * Determine if the maximum 3 version number matches are met
     */
    public static boolean matchVersionNumber(String version) {
        return !version.isEmpty() && VERSION_NUMBER_PATTERN.matcher(version).find();
    }
}
