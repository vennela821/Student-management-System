package com.apps.grade;

import com.apps.model.Grade;

public class SimpleGradePolicy implements GradePolicy
{

	@Override
	public Grade assignGrade(double averageMarks) 
	{
		if (averageMarks >= 90) return Grade.A;
        if (averageMarks >= 80) return Grade.B;
        if (averageMarks >= 70) return Grade.C;
        if (averageMarks >= 60) return Grade.D;
        return Grade.F;

	}

}
