package com.apps.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.apps.exception.FileFormatException;
import com.apps.exception.InvalidMarkException;
import com.apps.model.Mark;

/*
 * Reads marks data from marks.csv file
 * and converts each row into Mark object.
 */
public class MarksCsvReader extends CsvReader<Mark> {

    @Override
    public List<Mark> read(String filePath)
            throws IOException, FileFormatException, InvalidMarkException {

        List<Mark> marksList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            // Read and validate header
            String header = br.readLine();
            if (header == null || !header.contains("studentId")
                    || !header.contains("subject")
                    || !header.contains("marks")) {
                throw new FileFormatException("Invalid marks.csv header");
            }

            String line;
            while ((line = br.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length != 3) {
                    throw new FileFormatException("Invalid row: " + line);
                }

                String studentId = parts[0].trim();
                String subject = parts[1].trim();
                double marks;

                try {
                    marks = Double.parseDouble(parts[2].trim());
                } catch (NumberFormatException e) {
                    throw new FileFormatException("Marks not a number: " + line);
                }

                if (marks < 0 || marks > 100) {
                    throw new InvalidMarkException("Marks out of range: " + marks);
                }

                marksList.add(new Mark(studentId, subject, marks));
            }
        }

        return marksList;
    }
}
