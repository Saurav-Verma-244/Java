public class Main{
    public static void main(String[] args) {
        Student[] students = new Student[5];

        Student s1 = new Student();
        Student s2=new Student();

       // System.out.println(s2.rno);
       // System.out.println(s2.name);
       // System.out.println(s2.marks);

        Student s3=new Student(s1);
       // System.out.println(s3.name);
        //Student arpit=new Student(17,"Arpit",56);
        //System.out.println(arpit);

        Student  one=new Student();
        Student two=one;

        one.name="Sassori";
       // System.out.println(two.name);

       final A s7=new A("Saurav");
       s7.name="other name";
        System.out.println(s7.name);

    }
}

class Student{
    int rno;
    String name;
    float marks;

    Student (Student other){
        this.name=other.name;
        this.rno=other.rno;
        this.marks=other.marks;

    }
    Student(){
        this.rno=14;
        this.name="Saurav";
        this.marks=89;
    }


    // Student arpit=new Student(17,"Arpit",56);
    Student(int rno,String name ,float marks){
        this.rno=rno;
        this.name=name;
        this.marks=marks;

    }
}

class A{
    final int mun=89;
    String name;

    public A(String name) {
        this.name = name;
    }
}
