package com.apps.model;
public class SubjectStats 
{

    private final String subject;
    private final double mean;
    private final double median;
    private final double standardDeviation;

    public SubjectStats(String subject, double mean,
                        double median, double standardDeviation) 
    {
        this.subject = subject;
        this.mean = mean;
        this.median = median;
        this.standardDeviation = standardDeviation;
    }

    public String getSubject() 
   {
        return subject;
    }

    public double getMean() 
    {
        return mean;
    }

    public double getMedian() 
   {
        return median;
    }

    public double getStandardDeviation() 
   {
        return standardDeviation;
    }

    @Override
    public String toString() 
   {
        return String.format("Subject=%s, Mean=%.2f, Median=%.2f, SD=%.2f",subject, mean, median, standardDeviation);
    }
}

