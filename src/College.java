public class College {

    private String collegeName;
    private String collegeCity;

    College(){
        this.collegeName = "SVPM College Malegaon (BK)";
        this.collegeCity = "Baramati";
    }

    class Student{
        int rollno;
        String name;
        String dateOfBirth;

        Student(){
            this.rollno = 201;
            this.name = "Prajakta";
            this.dateOfBirth = "24/12/2005";
        }

        void display(){
            System.out.println("\n Roll No : " + rollno +
                    "\n Name : " + name +
                    "\n Date Of Birth : " + dateOfBirth +
                    "\n College Name : " + collegeName +
                    "\n College City : " + collegeCity);
        }
    }
}
