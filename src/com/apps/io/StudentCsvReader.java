package com.apps.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.apps.exception.FileFormatException;
import com.apps.model.Student;

public class StudentCsvReader extends CsvReader<Student> 
{

    @Override
    public List<Student> read(String filePath)
            throws IOException, FileFormatException 
{

        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) 
       {

            String header = br.readLine(); // first line
            if (header == null || !header.contains("id")
                    || !header.contains("name")) 
            {
                throw new FileFormatException("Invalid students.csv header");
            }

            String line;
            while ((line = br.readLine()) != null) 
            {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                if (parts.length < 3) 
                {
                    throw new FileFormatException("wrong student row: " + line);
                }
                String id = parts[0].trim();
                String name = parts[1].trim();
                String className = parts[2].trim();

                students.add(new Student(id, name, className));
            }
        }

        return students;
    }
}

