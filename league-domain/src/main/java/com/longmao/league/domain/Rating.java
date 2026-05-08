package com.longmao.league.domain;

public record Rating(int value) {
    public Rating {
        if (value < 1 || value > 5) {
            throw new IllegalArgumentException("rating must be between 1 and 5");
        }
    }
}
