package org.vishal.interview.exl;


public class Test extends Demo {
    public static void main(String[] args) {

        System.out.println(getNum());

        Demo d = null;
        d = new Test();
        d.demo();

    }

    public static void demo(){
        System.out.println("Test method is called");
    }

    public static int getNum(){
        try{
            //throw new RuntimeException();
            return 10;
        }
        catch (Exception e){
            return 20;
        }
        finally {
            return 30;
        }
    }

}


class Demo {
    public static void demo(){
        System.out.println("Demo method is called");
    }
}