public class MainClass4
{
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book();

        b1.title = "Java Basics";
        b1.author = "James";
        b1.price = 500;

        b2.title = "OOP Concepts";
        b2.author = "Robert";
        b2.price = 650;

        System.out.println(b1.title + " " + b1.author + " " + b1.price);
        System.out.println(b2.title + " " + b2.author + " " + b2.price);
    }
}