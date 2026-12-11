package com.redlimerl.speedrunigt.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Minimal semantic-version and Fabric-style predicate support used by custom categories. */
public final class VersionHelper {
    private VersionHelper() {}

    public static boolean isOlderThan(String currentVersion, String foundVersion) {
        return compare(currentVersion, foundVersion) < 0;
    }

    public static boolean matches(String predicate, String version) {
        if (predicate == null || predicate.isBlank() || predicate.trim().equals("*")) return true;

        for (String alternative : predicate.split("\\|\\|")) {
            boolean matches = true;
            for (String term : alternative.trim().split("\\s+")) {
                if (!term.isBlank() && !matchesTerm(term, version)) {
                    matches = false;
                    break;
                }
            }
            if (matches) return true;
        }
        return false;
    }

    private static boolean matchesTerm(String term, String version) {
        String operator = "=";
        String expected = term;
        for (String candidate : new String[]{">=", "<=", ">", "<", "=", "~", "^"}) {
            if (term.startsWith(candidate)) {
                operator = candidate;
                expected = term.substring(candidate.length());
                break;
            }
        }

        if (expected.contains("*") || expected.toLowerCase(Locale.ROOT).contains("x")) {
            String normalized = expected.toLowerCase(Locale.ROOT).replace('*', 'x');
            String[] wanted = normalized.split("\\.");
            String[] actual = stripBuild(version).split("\\.");
            for (int i = 0; i < wanted.length; i++) {
                if (wanted[i].equals("x")) return true;
                if (i >= actual.length || !wanted[i].equals(actual[i])) return false;
            }
            return true;
        }

        int comparison = compare(version, expected);
        return switch (operator) {
            case ">=" -> comparison >= 0;
            case "<=" -> comparison <= 0;
            case ">" -> comparison > 0;
            case "<" -> comparison < 0;
            case "~" -> comparison >= 0 && major(version) == major(expected) && minor(version) == minor(expected);
            case "^" -> comparison >= 0 && major(version) == major(expected);
            default -> comparison == 0;
        };
    }

    public static int compare(String left, String right) {
        List<Integer> a = numericParts(stripBuild(left));
        List<Integer> b = numericParts(stripBuild(right));
        int size = Math.max(a.size(), b.size());
        for (int i = 0; i < size; i++) {
            int av = i < a.size() ? a.get(i) : 0;
            int bv = i < b.size() ? b.get(i) : 0;
            if (av != bv) return Integer.compare(av, bv);
        }
        return 0;
    }

    private static String stripBuild(String version) {
        return version.trim().split("[+-]", 2)[0];
    }

    private static List<Integer> numericParts(String version) {
        List<Integer> parts = new ArrayList<>();
        for (String part : version.split("\\.")) {
            String digits = part.replaceFirst("^(\\d+).*$", "$1");
            try {
                parts.add(Integer.parseInt(digits));
            } catch (NumberFormatException ignored) {
                parts.add(0);
            }
        }
        return parts;
    }

    private static int major(String version) {
        return numericParts(stripBuild(version)).get(0);
    }

    private static int minor(String version) {
        List<Integer> parts = numericParts(stripBuild(version));
        return parts.size() > 1 ? parts.get(1) : 0;
    }
}
