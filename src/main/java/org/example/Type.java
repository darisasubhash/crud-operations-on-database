package org.example;

public enum Type {
    FICTION,
    NON_FICTION,
    SCIENCE,
    HISTORY,
    TECHNOLOGY,
    MATHEMATICS,
    COMEDY,
    OTHER;

    public static Type fromString(String input){
        for(Type type:values()){
            if(type.name().equalsIgnoreCase(input)){
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid Book Type");
    }
}

