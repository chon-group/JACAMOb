package neck.model;

import java.io.Serializable;
import java.util.*;
import jason.mas2j.ClassParameters;


public class BodyParameters implements Serializable {
    private String name;
    private Map<String,ClassParameters> apparatus = new HashMap<>();
    private boolean debug = false;

   public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void addApparatus(String apparatusName, ClassParameters className) {
        apparatus.put(apparatusName,className);
    }

    public Set<Map.Entry<String, ClassParameters>> getApparatusEntries() {
        return apparatus.entrySet();
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("   body "+name+" {\n");
        for (String a: apparatus.keySet()) {
            s.append("      apparatus "+a+": "+apparatus.get(a)+"\n");
        }
        s.append("   }");
        return s.toString();
    }

}