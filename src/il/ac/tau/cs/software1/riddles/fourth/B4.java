package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;

public class B4 implements Iterator<String> {
    private String[] args;
    private int reps;

    private int currRep = 0;
    private int argIdx = 0;

    public B4(String[] args, int randNum) {
        this.args = args;
        this.reps = randNum;
    }

    @Override
    public boolean hasNext() {
        return currRep < reps;
    }

    @Override
    public String next() {
        String arg = args[argIdx];
        argIdx++;
        if (argIdx == args.length) {
            argIdx = 0;
            currRep++;
        }
        return arg;
    }
}
