impport java.util.scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();
        
        if(marks >= 90) {
            System.out.println("Grade: A - Excellent");
        } else if(marks >= 75) {
            System.out.println("Grade: B - Good");
        } else if(marks >= 50) {
            System.out.println("Grade: C - Average");
        } else {
            System.out.println("Grade: F - Fail");
        }
        
        sc.close();
    }
}
