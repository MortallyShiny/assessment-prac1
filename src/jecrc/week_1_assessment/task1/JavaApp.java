package jecrc.week_1_assessment.task1;

import java.util.ArrayList;
import java.util.List;

public class JavaApp {
	
	public void run() {
		
		 List<Trainee> list = new ArrayList<>();

	        list.add(new TechnicalTrainee("T01", "Amit", "Technical", 12));
	        list.add(new SoftSkillTrainee("T02", "Neha", "Soft Skill", 15));
	        list.add(new TechnicalTrainee("T03", "Rohit", "Technical", 9));
	        list.add(new SoftSkillTrainee("T04", "Sneha", "Soft Skill", 20));

	        TrainingReport report = new TrainingReport(list);
	        report.generateReport();
		
	}
	
	

}
