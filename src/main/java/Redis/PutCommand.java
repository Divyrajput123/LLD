package Redis;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PutCommand implements Command{
    private Redis redis;

    public PutCommand(Redis redis) {
        this.redis = redis;
    }

    @Override public void execute() {
        Scanner kb = new Scanner(System.in);
        String key=kb.next();
        Object values[] = kb.nextLine().trim().split(" ");
        List<Pair<String,Object>> pairList = new ArrayList<>();
        for(int i=0;i< values.length;i=i+2){
            Pair p = new Pair((String) values[i],values[i+1]);
            pairList.add(p);

        }

        redis.put(key,pairList);
        System.out.println(key+": "+redis.get(key).stream().map(s->s.toString()).collect(Collectors.joining(",")));
    }
}
