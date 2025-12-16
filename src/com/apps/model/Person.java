package com.apps.model;

public class Person 
{

    private final String id;   
    private final String name; 

    public Person(String id, String name) 
    {
        this.id = id;
        this.name = name;
    }

    public String getId() 
  {
        return id;
    }

    public String getName() 
   {
        return name;
    }

    @Override
    public String toString() 
    {
        return id + " - " + name;
    }

    
    @Override
    public boolean equals(Object obj) 
   {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return id != null && id.equals(other.id);
    }

    @Override
    public int hashCode() 
   {
        return id == null ? 0 : id.hashCode();
    }
}

