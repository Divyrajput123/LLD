package Redis;

public enum CommandEnum {
    GET("get"),
    PUT("put"),
    DELETE("delete"),
    KEYS("keys"),
    SEARCH("search"),
    EXIT("exit");
    public final String value;

    CommandEnum(String value) {
        this.value = value;
    }
}
