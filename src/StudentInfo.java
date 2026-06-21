import java.util.Scanner;
public class StudentInfo {
    public static void main(String[] args) {



                Scanner scanner = new Scanner(System.in);
                System.out.println("Enter your Full Name");
                String FName = scanner.nextLine();


                System.out.println("Enter your Index");
                String Index = scanner.nextLine();

                System.out.println("Enter your age");
                byte age = scanner.nextByte();
                scanner.nextLine();

                System.out.println("Enter your gender");
                String gender = scanner.nextLine();

                //      finding gender
                if (gender.equalsIgnoreCase("male")){
                    gender = "M";
                } else if (gender.equalsIgnoreCase("female")) {
                    gender = "F";

                }else {
                    System.out.println("Wrong entry");
                    return;
                }

                System.out.println("Enter your department");
                String Department = scanner.nextLine();

                System.out.println("Enter your level");
                short  Level = scanner.nextShort();

                System.out.println("Enter your GPA");
                float gpa = scanner.nextFloat();


                // finding adult stats
                String Apr;
                if (age >= 18){
                    Apr = "YES";
                }else {
                    Apr = "NO";
                }

                // finding gpa class
                String gpaStat;
                if (gpa >= 3.5 && gpa <=4.0){
                    gpaStat = "First Class";
                } else if (gpa >=3.0 && gpa <=3.49) {
                    gpaStat = "Second Class Upper";
                } else if (gpa >=2.5 && gpa <= 2.99) {
                    gpaStat = "Second Class Lower";
                } else if (gpa < 2.5) {
                    gpaStat = "Pass";
                }else {
                    System.out.println("wrong entry");
                    return;
                }


                System.out.printf("""
                ==== STUDENT PROFILE ====
                +   Name:           %s
                +   Index:          %s
                +   Age:            %d
                +   Gender:         %s
                +   Department:     %s
                +   Level:          %d
                +   GPA:            %.2f
                
                +   Adult Status:   %s
                +   Academic Class: %s
                
                =======================""",FName,Index,age,gender,Department,Level,gpa,Apr,gpaStat);

    }
}
