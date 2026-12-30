class book{
    String title;
    String author;
    double price;
    book(){
        title = "java basics";
        author = "unknown";
        price = 200;
    }
    book(String t, String a){
        title = t;
        author = a;
        price = 150;
    }
    book(String t, String a, double p){
        title = t;
        author = a;
        price = p;
    }
    void display(){
        System.out.println("book title:"+title);
        System.out.println("author:"+author);
        System.out.println("price:"+price);
    }
}
public class BookandVehicle {
    public static void main(String[] args) {
        book b = new book();
        b.display();
        book b1 = new book("python","Raman");
        b1.display();
        book b2 = new book("data structures","Ram",270);
        b2.display();
    }
}