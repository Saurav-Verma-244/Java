package OOPS.staticExample;

//demo to show initialisation of static
public class StaticBlock {
    static int a=5;
    static int b
            ;

    static{
        System.out.println("Inside static block");
        b=a*4;
    }

    static void main(String[] args) {
        StaticBlock obj=new StaticBlock();
        System.out.println(StaticBlock.a + "  " + StaticBlock.b);

        StaticBlock.b +=3;
        StaticBlock ob2j=new StaticBlock();
        System.out.println(StaticBlock.a + "  " + StaticBlock.b);


    }




}
