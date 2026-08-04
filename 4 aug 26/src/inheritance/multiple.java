package inheritance;

interface Kolkata{
    void method1();
}
interface Mumbai{
    void method2();
}
interface Bengaluru{
    void method3();
}
class child implements Kolkata,Mumbai,Bengaluru{
    public void method1(){
        System.out.println("from Kolkata");
    }

    public void method2(){
        System.out.println("from Mumbai");
    }

    @Override
    public void method3() {
        System.out.println("from Bengaluru");
    }
}

public class multiple {
    public static void main(String[] args){
        child d=new child();
        d.method1();
        d.method2();
        d.method3();

    }
}
