package Redis;

import java.util.Scanner;
import java.util.stream.Collectors;

public class GetCommand implements Command{
    private Redis redis;

    public GetCommand(Redis redis) {
        this.redis = redis;
    }

    @Override public void execute() {
        Scanner kb = new Scanner(System.in);
        String key = kb.nextLine();
        System.out.println(redis.get(key).stream().map(m->m.toString()).collect(Collectors.joining(",")));
    }
}
