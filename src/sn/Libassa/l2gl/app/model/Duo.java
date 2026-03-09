package sn.Libassa.l2gl.app.model;

import java.util.Objects;

public final class Duo<A, B> {

    private final A a;
    private final B b;

    public Duo(A a, B b) {

        if (a == null || b == null) {
            throw new IllegalArgumentException("Les valeurs ne peuvent pas etre null");
        }

        this.a = a;
        this.b = b;
    }

    public A getA() {
        return a;
    }

    public B getB() {
        return b;
    }

    @Override
    public String toString() {
        return "Duo[" + a + ", " + b + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Duo<?, ?> duo)) return false;
        return Objects.equals(a, duo.a) && Objects.equals(b, duo.b);
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }
}