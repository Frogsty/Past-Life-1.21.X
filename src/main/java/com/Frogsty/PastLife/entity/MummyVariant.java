package com.Frogsty.PastLife.entity;

import java.util.Arrays;
import java.util.Comparator;

public enum MummyVariant {
    MUMMY_BLIND(0),
    MUMMY_WHOLE_FACE(1),
    MUMMY_MOUTH_COVER(2),
    MUMMY_ONE_EYE(3);

    public static final MummyVariant[] BY_ID = Arrays.stream(values()).sorted(Comparator.
            comparingInt(MummyVariant::getId)).toArray(MummyVariant[]::new);
    private final int id;

    MummyVariant(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public static MummyVariant byId(int id) {
        return BY_ID[id % BY_ID.length];
    }

}
