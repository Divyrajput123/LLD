package Redis;

public class Pair<S, O> {
    String key;
    Object value;

    public Pair(String key, Object value) {
        this.key = key;
        this.value = value;
    }

    @Override public String toString() {
        return key+":"+value;
    }
}
