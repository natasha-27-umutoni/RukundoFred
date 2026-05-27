//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student student=new Student(80,90,70,"natasha");

        System.out.println( "English: "  + student.getEnglish());
        System.out.println("Science: " +   student.getScience());
        System.out.println( "math: " +  student.getMath());
        System.out.println( "name:"  + student.getStudentName());
        int marks= student.CalculateAverage();
        System.out.println( "average:" + marks);







       if (marks>=90&&marks<=100){
           System.out.println("A");
       } else if (marks>=80&&marks<=89) {
           System.out.println("B");
       } else if (marks>=70&&marks<=79) {
           System.out.println("C");
       } else if (marks>=60&&marks<=69) {
           System.out.println("D");
       } else if (marks<60) {
           System.out.println("fail");
       }



    }

}