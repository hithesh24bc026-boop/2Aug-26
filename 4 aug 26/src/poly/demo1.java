package poly;

class Parent{
    int x=10;
    void display(){
        System.out.println("from Parent class");
    }}
 class child extends Parent{
        void print(){
            System.out.println("super.x");
            super.display();
        }
 }
public class demo1 {
    public static void main(String[] args){
        child c=new child();
        c.print();
    }
}
