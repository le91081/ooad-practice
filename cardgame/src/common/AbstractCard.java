package common;


public abstract class AbstractCard<C extends AbstractCard<C>> implements Comparable<C> {

    public abstract int compareTo(C other);

    public abstract String toString();
}
