package OOPS.staticExample;

public class Main {
    static void main(String[] args) {
//        Human saurav=new Human(22,"Saurav",10000,false);
//        Human sassori=new Human(34,"Sassori",23333,true);
//        Human deidara =new Human(39,"Deidara",233553,true);
//        //System.out.println(saurav.name);
//        System.out.println(saurav.population);
//        System.out.println(sassori.population );
//        System.out.println(deidara.population );

          //greeting();
          fun();
    }

    //this is independent of object
    static void fun(){
        Main obj=new Main();
        obj.greeting();
    }

    //dependent on objects
    void greeting(){
        System.out.println("Hello World !");
    }
}
