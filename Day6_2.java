public class Day6_2 {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder(10);

        System.out.println("Initial Capacity: " + sb.capacity());
        System.out.println("Initial Length: " + sb.length());

        sb.append("HelloWorld");

        System.out.println("\nAfter adding 10 characters:");
        System.out.println("Capacity: " + sb.capacity());
        System.out.println("Length: " + sb.length());

        sb.append("Java");
//New capacity=old capacity*2+2
        System.out.println("\nAfter exceeding capacity:");
        System.out.println("Capacity: " + sb.capacity());
        System.out.println("Length: " + sb.length());
    }
}