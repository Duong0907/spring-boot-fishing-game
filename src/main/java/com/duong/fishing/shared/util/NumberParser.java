package com.duong.fishing.shared.util;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.function.Function;

public final class NumberParser {

    private NumberParser() {}

    public static Optional<Integer> parseInt(String value) {
        return parse(value, Integer::parseInt);
    }

    public static Optional<Long> parseLong(String value) {
        return parse(value, Long::parseLong);
    }

    public static Optional<BigDecimal> parseDecimal(String value) {
        return parse(value, BigDecimal::new);
    }

    private static <T> Optional<T> parse(String value, Function<String, T> parser) {
        if (value == null || value.isBlank()) {
            return Optional.empty();
        }

        try {
            return Optional.of(parser.apply(value.trim()));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
