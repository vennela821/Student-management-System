package com.apps.report;

import java.util.Map;

import com.apps.model.Student;

public class ConsoleReportWriter implements ReportWriter
{

	@Override
	public void writeRankList(Map<Student, Double> totals) 
	{
		 System.out.println("\n Ranklist (Console) ");
	        int rank = 1;
	        for (Map.Entry<Student, Double> e : totals.entrySet()) 
	        {
	            System.out.printf("%d. %s -> %.2f%n",rank++, e.getKey(), e.getValue());
	        }

		
	}

}