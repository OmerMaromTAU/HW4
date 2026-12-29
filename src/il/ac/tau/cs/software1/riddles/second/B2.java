package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    public A2 getA(int num) {
        return new B2(num);
    }

    private int reps;

    public B2() {
    }

    public B2(int num) {
        this.reps = num + 1;
    }

    @Override
    public String foo(String str) {
        return str.substring(0, str.length() / reps);
    }
}
