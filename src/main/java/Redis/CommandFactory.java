package Redis;

public class CommandFactory {
    public static Command getCommand(CommandEnum type){
        return switch (type){
            case GET -> new GetCommand(Redis.getRedisInstance());
            case PUT -> new PutCommand(Redis.getRedisInstance());
            case DELETE -> new DeleteCommand(Redis.getRedisInstance());
            case KEYS -> new KeysCommand(Redis.getRedisInstance());
            case SEARCH -> new SearchCommand(Redis.getRedisInstance());
            case EXIT -> null;
        };
    }
}
