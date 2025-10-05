package Redis;

import java.util.Scanner;

public class DeleteCommand implements Command{
    private Redis redis;

    public DeleteCommand(Redis redis) {
        this.redis = redis;
    }

    @Override public void execute() {
        Scanner kb=new Scanner(System.in);
        String key=kb.next();
        System.out.println(redis.delete(key));
    }
}
