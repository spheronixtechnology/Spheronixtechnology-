package inheritance.single;

public class child extends parent{
    void college(){
        System.out.println("I Am Student");
    }
    void age(){
        System.out.println("This code is single inheritance");
    }
    public static void main(String[] args) {
        child c3=new child();
        c3.college();
        c3.age();
        c3.name();
        c3.car();
    }
}
