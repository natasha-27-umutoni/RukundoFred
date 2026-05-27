public class Student {
    private int math;
    private int science;
    private  int english;
    private String studentName;
    public int marks;

    public  Student (int math, int science, int english, String studentName){
        this.math=math;
        this.science=science;
        this.english=english;
        this.studentName=studentName;
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }

    public int getScience() {
        return science;
    }

    public void setScience(int science) {
        this.science = science;
    }

    public int getEnglish() {
        return english;
    }

    public void setEnglish(int english) {
        this.english = english;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int CalculateAverage(){
        return (math+science+english)/3;
    }
}
