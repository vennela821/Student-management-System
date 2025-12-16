package com.apps.report;

public class ReportWriterFactory 
{
	public static ReportWriter create(String type) 
	{
        if ("console".equalsIgnoreCase(type)) 
        {
            return new ConsoleReportWriter();
        }
        if ("csv".equalsIgnoreCase(type)) 
        {
            return new CsvReportWriter("grades.csv");
        }
        return new ConsoleReportWriter();
    }


}
