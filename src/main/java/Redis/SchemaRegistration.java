package Redis;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SchemaRegistration {
    private Map<String,Object>dataTypeMap;

    public SchemaRegistration() {
        this.dataTypeMap = new HashMap<>();
    }

    public String getDataType(String value){
         if (isBoolean(value))
             return "boolean";
         else if (isInteger(value)) {
             return "integer";

         }
         else if (isDouble(value)) {
             return "double";
         }
         else
             return "string";

    }

    public boolean isBoolean(String type){
        if (type.equals("true")||type.equals("false"))
            return true;
        else
            return false;
    }

    public boolean isInteger(String type){
        try{
            Integer.parseInt(type);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public boolean isDouble(String type){
        try{
            Double.parseDouble(type);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public void validateAndRegisterSchema(List<Pair<String, Object>>pairList) throws InvalidDataTypeException{
        for (Pair p:pairList){
              if (dataTypeMap.containsKey(p.key)){
                  if (!dataTypeMap.get(p.key).equals(getDataType((String) p.value)))
                      throw new InvalidDataTypeException("Data type mismatch");
              }
              else{
                  dataTypeMap.put(p.key,getDataType((String) p.value));
              }
        }
    }
}
