
import java.util.*;
import java.util.function.*;

public class ListaGenerica<T> {
    private final LinkedList<T> data = new LinkedList<>();
    public void add(T v) { data.add(v); }
    public boolean removeIf(Predicate<T> p) { return data.removeIf(p); }
    public T findFirst(Predicate<T> p) { for (T t: data) if (p.test(t)) return t; return null; }
    public void forEach(Consumer<T> c) { data.forEach(c); }
    public int size() { return data.size(); }
    public boolean isEmpty() { return data.isEmpty(); }
    public List<T> toList() { return new ArrayList<>(data); }
    @Override public String toString() { return data.toString(); }
}
