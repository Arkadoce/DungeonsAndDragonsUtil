package logic;

import java.util.Random;

public abstract class Generator<T> {
    protected Random random = new Random();

    public abstract T generate();
}
