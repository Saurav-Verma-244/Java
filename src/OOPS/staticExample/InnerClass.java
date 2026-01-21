package OOPS.staticExample;


public class InnerClass {

    static class Test{
        String name;

        public Test(String name) {
            this.name = name;
        }
    }

    static void main(String[] args) {
        Test a=new Test("Saurav");
        Test b=new Test("Itachi");

        System.out.println(a.name);
        System.out.println(b.name);
    }
}
