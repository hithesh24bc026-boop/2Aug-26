package inheritance;

class Nitte{
    void display() {
        System.out.println("from nitte instutute");
    }
}
class Nsam extends Nitte{
    void nsam(){
        System.out.println("from nsam clg");
    }
}
class Nmamit extends Nitte{
    void nmamit(){
        System.out.println("from nmamit clg");
    }
}

public class inherit {
    public static void main(String[] args){
        Nsam n1=new Nsam();
        n1.display();
        n1.nsam();
        Nmamit n2=new Nmamit();
        n2.display();
        n2.nmamit();
    };
}
