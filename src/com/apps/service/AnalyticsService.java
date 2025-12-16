package com.apps.service;

import java.util.List;
import java.util.Map;

import com.apps.grade.GradePolicy;
import com.apps.model.Grade;
import com.apps.model.Student;
import com.apps.model.SubjectStats;

public interface AnalyticsService 
{
	void loadData(String studentsCsv, String marksCsv) throws Exception;

    List<Student> getStudents();

    Map<String, SubjectStats> computeSubjectStats();

    Map<Student, Double> computeTotalMarksByStudent();

    Map<Student, Double> computeAverageMarksByStudent();

    Map<Grade, Long> gradeFrequency(GradePolicy policy);


}
