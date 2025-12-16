package com.apps.model;
public class Mark 
{

    private final String studentId; 
    private final String subject;   
    private final double marks;     
    public Mark(String studentId, String subject, double marks) 
   {
        this.studentId = studentId;
        this.subject = subject;
        this.marks = marks;
    }

    public String getStudentId() 
    {
        return studentId;
    }

    public String getSubject() 
   {
        return subject;
    }

    public double getMarks() 
   {
        return marks;
    }

    @Override
    public String toString() 
   {
        return studentId + "," + subject + "," + marks;
    }
}
