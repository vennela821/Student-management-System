package com.apps.report;

import java.util.Map;

import com.apps.model.Student;

public interface ReportWriter 
{
	void writeRankList(Map<Student, Double> totals);

}
