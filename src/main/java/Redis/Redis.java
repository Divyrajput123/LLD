package Redis;

import java.util.*;
import java.util.stream.Collectors;

public class Redis {

    private final static int size=100;
    private static Map<String, List<Pair<String, Object>>> memory;

    private SchemaRegistration schemaRegistration;


    private volatile static Redis redis;
    private Command command;

    private Redis(){
        schemaRegistration = new SchemaRegistration();
    }

    public static Redis getRedisInstance(){
        if(redis!=null)
            return redis;
        else{
            synchronized (Redis.class){
                if (redis==null){
                    redis = new Redis();
                    memory = new HashMap<>(size);
                }
                return redis;
            }
        }

    }

    public List<Pair<String, Object>> get(String key){
        if (memory.containsKey(key))
            return memory.get(key);
        else
            return null;
    }

    public List<String> search(String attributeKey, Object attributeValue){
        List<List<Pair<String,Object>>>pairs=memory.values().stream().filter(p->{
            return p.stream().anyMatch(e->e.key.equals(attributeKey) && e.value.equals(attributeValue));
        }).collect(Collectors.toList());
        List<String> keys=new ArrayList<>();
        for(Map.Entry<String,List<Pair<String,Object>>>m:memory.entrySet()){
            if(pairs.contains(m.getValue()))
                keys.add(m.getKey());
        }
        Collections.sort(keys);
        return keys;
    }

    public boolean delete(String key){
        if (memory.containsKey(key)) {
            memory.remove(key);
            return true;
        }
        return false;

    }

    public List<String>keys(){
        return memory.keySet().stream().sorted().toList();
    }

    public synchronized List<Pair<String, Object>> put(String key, List<Pair<String, Object>> listOfAttributePairs){
        schemaRegistration.validateAndRegisterSchema(listOfAttributePairs);
        return memory.put(key,listOfAttributePairs);
    }
}
