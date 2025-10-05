package Redis;

import java.util.Scanner;
import java.util.stream.Collectors;

public class SearchCommand implements Command{
    private Redis redis;

    public SearchCommand(Redis redis) {
        this.redis = redis;
    }

    @Override public void execute() {
        Scanner kb  = new Scanner(System.in);
        String key=kb.next();
        Object value = kb.next();
        redis.search(key,value);
        System.out.println(redis.search(key,value).stream().collect(Collectors.joining(",")));
    }
}
