public class Student {

    private String name;
    private String lastName;
    private int number;
    private String department;
    private double average;

    public Student(String name,String lastName,int number,String department,double average){
        this.name=name;
        this.lastName=lastName;
        this.number=number;
        this.department=department;
        this.average=average;
    }

    public int getNumber() { return number; }
    public void setName(String name) { this.name = name;}
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setDepartment(String department) { this.department = department; }
    public void setAverage(double average) { this.average = average; }

    public String getLetterGrade(){
        if (average >= 90)
            return "AA";
        else if (average >= 85)
            return "BA";
        else if (average >= 70)
            return "BB";
        else if (average >= 60)
            return "CC";
        else if (average >= 50)
            return "DD";
        else
            return "FF";

    }

    public String toString(){
        return  " Numara: "+ number +
                " Ad: "+ name +
                " Soyad: "+ lastName +
                " Bölüm: "+ department +
                " Ortalama: "+ average +
                " Harf Notu: "+ getLetterGrade();
    }
}
