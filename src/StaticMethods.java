public class StaticMethods {
    static int x=200;
    static void display(){
        System.out.println("sandhyamad");
    }
}
class StaticDemo{
    static void main(String[] args) {
        StaticMethods.display();
        System.out.println(StaticMethods.x);

    }
}
