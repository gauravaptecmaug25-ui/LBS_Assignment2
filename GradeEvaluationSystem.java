class GradeEvaluationSystem{
	
	public static void main(String args[]){
		int maths = 80;
		int science = 60;
		int history = 50;
		int avgMarks = (maths + science + history) / 3;
		
		if(avgMarks >= 90){
			System.out.println("AverageMarks: " + avgMarks + "\n" + "Grade A");
		}else if(avgMarks >= 70 || avgMarks < 90){
			System.out.println("AverageMarks: " + avgMarks + "\n" + "Grade B");
		}else if(avgMarks >= 50 || avgMarks < 70){
			System.out.println("AverageMarks: " + avgMarks + "\n" + "Grade C");
		}else if(avgMarks >= 30 || avgMarks < 50){
			System.out.println("AverageMarks: " + avgMarks + "\n" + "Grade D");
		}else if(avgMarks < 30){
			System.out.println("AverageMarks: " + avgMarks + "\n" + "Fail!");
		}
	}
}