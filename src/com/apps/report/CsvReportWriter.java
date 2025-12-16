package com.apps.report;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import com.apps.model.Student;

public class CsvReportWriter implements ReportWriter
{

	 private final String filePath;

	    public CsvReportWriter(String filePath) 
	   {
	        this.filePath = filePath;
	    }

	    @Override
	    public void writeRankList(Map<Student, Double> totals) 
	    {
	        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) 
	        {
	            pw.println("rank,studentId,name,class,totalMarks");
	            int rank = 1;
	            for (Map.Entry<Student, Double> e : totals.entrySet()) 
	            {
	                Student s = e.getKey();
	                double total = e.getValue();
	                pw.printf("%d,%s,%s,%s,%.2f%n",rank++, s.getId(), s.getName(), s.getClassName(), total);
	            }
	            System.out.println("Ranklist exported to " + filePath);
	        } 
	        catch (IOException e) 
	        {
	            System.out.println("Error writing CSV: " + e.getMessage());
	        }
	    }


}
