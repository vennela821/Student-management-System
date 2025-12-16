package com.apps.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.apps.exception.FileFormatException;
import com.apps.exception.InvalidMarkException;
import com.apps.grade.GradePolicy;
import com.apps.io.MarksCsvReader;
import com.apps.io.StudentCsvReader;
import com.apps.model.Grade;
import com.apps.model.Mark;
import com.apps.model.Student;
import com.apps.model.SubjectStats;

public class AnalyticsServiceImpl implements AnalyticsService
{

	// In-memory storage
    private final Map<String, Student> studentsById = new HashMap<>();
    private final List<Mark> marks = new ArrayList<>();

    @Override
    public void loadData(String studentsCsv, String marksCsv)
            throws IOException, FileFormatException, InvalidMarkException 
    {

        studentsById.clear();
        marks.clear();

        // Load students
        StudentCsvReader studentReader = new StudentCsvReader();
        for (Student s : studentReader.read(studentsCsv)) 
        {
            studentsById.put(s.getId(), s);
        }

        // Load marks
        MarksCsvReader marksReader = new MarksCsvReader();
        marks.addAll(marksReader.read(marksCsv));

        System.out.printf("Loaded %d students and %d marks.%n",
                studentsById.size(), marks.size());
    }

    @Override
    public List<Student> getStudents() 
    {
        return new ArrayList<>(studentsById.values());
    }

    @Override
    public Map<String, SubjectStats> computeSubjectStats() 
    {

        // subject -> list of marks
        Map<String, List<Double>> marksBySubject = new LinkedHashMap<>();

        for (Mark m : marks) 
        {
            String subject = m.getSubject();
            marksBySubject
                    .computeIfAbsent(subject, s -> new ArrayList<>())
                    .add(m.getMarks());
        }

        Map<String, SubjectStats> statsMap = new LinkedHashMap<>();

        for (Map.Entry<String, List<Double>> e : marksBySubject.entrySet()) 
        {
            String subject = e.getKey();
            List<Double> list = e.getValue();

            double[] arr = new double[list.size()];
            for (int i = 0; i < list.size(); i++) arr[i] = list.get(i);

            double mean = computeMean(arr);
            double median = computeMedian(arr);
            double sd = computeStdDev(arr, mean);

            statsMap.put(subject, new SubjectStats(subject, mean, median, sd));
        }

        return statsMap;
    }

    @Override
    public Map<Student, Double> computeTotalMarksByStudent() 
    {
        // studentId -> total
        Map<String, Double> totalsById = new HashMap<>();

        for (Mark m : marks) 
        {
            String sid = m.getStudentId();
            double current = totalsById.getOrDefault(sid, 0.0);
            totalsById.put(sid, current + m.getMarks());
        }

        // sort by total descending
        List<Map.Entry<String, Double>> entries =
                new ArrayList<>(totalsById.entrySet());

        entries.sort((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()));

        Map<Student, Double> result = new LinkedHashMap<>();
        for (Map.Entry<String, Double> e : entries) 
        {
            Student s = studentsById.get(e.getKey());
            if (s != null) 
            {
                result.put(s, e.getValue());
            }
        }
        return result;
    }

    @Override
    public Map<Student, Double> computeAverageMarksByStudent() 
    {
        // studentId -> (sum, count)
        Map<String, double[]> sumsCounts = new HashMap<>();

        for (Mark m : marks) 
        {
            String sid = m.getStudentId();
            double[] pair = sumsCounts.getOrDefault(sid, new double[]{0.0, 0.0});
            pair[0] += m.getMarks(); // sum
            pair[1] += 1;            // count
            sumsCounts.put(sid, pair);
        }

        Map<Student, Double> avgMap = new LinkedHashMap<>();
        for (Map.Entry<String, double[]> e : sumsCounts.entrySet()) 
        {
            Student s = studentsById.get(e.getKey());
            if (s != null) 
            {
                double sum = e.getValue()[0];
                double count = e.getValue()[1];
                avgMap.put(s, sum / count);
            }
        }
        return avgMap;
    }

    @Override
    public Map<Grade, Long> gradeFrequency(GradePolicy policy) 
    {

        Map<Student, Double> avgMap = computeAverageMarksByStudent();

        // Stream: map average marks -> Grade, then group and count
        return avgMap.values().stream()
                .map(policy::assignGrade)
                .collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()
                ));
    }

    // basic statistics helpers ( core loops )

    private double computeMean(double[] arr) 
    {
        if (arr.length == 0) return 0;
        double sum = 0;
        for (double v : arr) sum += v;
        return sum / arr.length;
    }

    private double computeMedian(double[] arr) 
    {
        if (arr.length == 0) return 0;
        double[] copy = arr.clone();
        Arrays.sort(copy);
        int n = copy.length;
        if (n % 2 == 1) 
        {
            return copy[n / 2];
        } 
        else 
        {
            return (copy[n / 2 - 1] + copy[n / 2]) / 2.0;
        }
    }

    private double computeStdDev(double[] arr, double mean) 
    {
        if (arr.length == 0) return 0;
        double sumSq = 0;
        for (double v : arr) 
        {
            double diff = v - mean;
            sumSq += diff ;
        }
        return Math.sqrt(sumSq / arr.length);
    }

}
