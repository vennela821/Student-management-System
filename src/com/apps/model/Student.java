package com.apps.model;
public class Student extends Person 
{

    private final String className; // e.g. "CS-A"

    public Student(String id, String name, String className) 
    {
        super(id, name);         // call Person constructor
        this.className = className;
    }

    public String getClassName() 
   {
        return className;
    }

    @Override
    public String toString() 
   {
        return super.toString() + " (" + className + ")";
    }
}

