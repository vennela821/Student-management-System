package com.apps.app;

import java.util.Map;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import com.apps.grade.GradePolicy;
import com.apps.grade.SimpleGradePolicy;
import com.apps.model.Grade;
import com.apps.model.Student;
import com.apps.model.SubjectStats;
import com.apps.report.ReportWriter;
import com.apps.report.ReportWriterFactory;
import com.apps.service.AnalyticsService;
import com.apps.service.AnalyticsServiceImpl;

public class Main 
{
    private static final String STUDENTS_CSV = "students.csv";
    private static final String MARKS_CSV = "marks.csv";

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);
        AnalyticsService analytics = new AnalyticsServiceImpl();
        GradePolicy gradePolicy = new SimpleGradePolicy();

        try 
        {
            analytics.loadData(STUDENTS_CSV, MARKS_CSV);
        } 
        catch (Exception e) 
        {
            System.out.println("Error loading data: " + e.getMessage());
            sc.close();
            return;
        }

        int choice;
        do 
        {
            printMenu();
            System.out.print("Enter choice: ");
            while (!sc.hasNextInt()) 
            {
                System.out.print("Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) 
            {
                case 1 -> showSubjectStats(analytics);
                case 2 -> showRanklistConsole(analytics);
                case 3 -> exportRanklistCsv(analytics);
                case 4 -> showGradeFrequency(analytics, gradePolicy);
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void printMenu() 
    {
        System.out.println("\n Academic Performance Analytics System ");
        System.out.println("1. View subject-wise statistics");
        System.out.println("2. View ranklist (console)");
        System.out.println("3. Export ranklist to grades.csv");
        System.out.println("4. Show grade distribution (A/B/C/..)");
        System.out.println("0. Exit");
    }

    private static void showSubjectStats(AnalyticsService analytics) 
    {
        Map<String, SubjectStats> stats = analytics.computeSubjectStats();
        System.out.println("\nSubject-wise statistics:");
        for (SubjectStats s : stats.values()) 
        {
            System.out.println(s);
        }
    }

    private static void showRanklistConsole(AnalyticsService analytics) 
    {
        Map<Student, Double> totals = analytics.computeTotalMarksByStudent();
        ReportWriter writer = ReportWriterFactory.create("console");
        writer.writeRankList(totals);
    }

    private static void exportRanklistCsv(AnalyticsService analytics) 
    {
        Map<Student, Double> totals = analytics.computeTotalMarksByStudent();
        ReportWriter writer = ReportWriterFactory.create("csv");
        writer.writeRankList(totals);
    }

    private static void showGradeFrequency(AnalyticsService analytics,
                                           GradePolicy policy) 
    {
        Map<Grade, Long> freq = analytics.gradeFrequency(policy);
        System.out.println("\n Grade distribution (by average marks):");
        List<Grade> gradeList = new ArrayList<>(freq.keySet());

        for (Grade g : gradeList) {
            long count = freq.getOrDefault(g, 0L);
            System.out.println(g + " : " + count);
        }
    }

    

}
