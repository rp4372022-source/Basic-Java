
public class InterviewTest {
    static { System.out.print("A"); }

    { System.out.print("B"); } // this is called an instance block ,

    // as we know the static block initiate first when class load,
    // the instance block runs when object is created
    public InterviewTest() {
        System.out.print("C");
    }

    public static void main(String[] args) {
        System.out.print("D");
        InterviewTest t1 = new InterviewTest();
        InterviewTest t2 = new InterviewTest();

        //Output : ADBCBC
    }
}
