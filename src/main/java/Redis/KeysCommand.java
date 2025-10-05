package Redis;

import java.util.stream.Collectors;

public class KeysCommand implements Command{
    private Redis redis;

    public KeysCommand(Redis redis) {
        this.redis = redis;
    }

    @Override public void execute() {
        System.out.println(redis.keys().stream().collect(Collectors.joining(",")));
        redis.keys();
    }
}
