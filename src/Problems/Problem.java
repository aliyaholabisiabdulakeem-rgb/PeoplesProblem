package Problems;

public class Problem<ProblemType> {
    private String name;
    private String description;
    private ProblemType type;
    private boolean isSolved;

    public Problem(String problemName, ProblemType problemType) {
        name = problemName;
        type = problemType;
        isSolved = false;
    }

    public String getName() {

        return name;
    }

    public ProblemType getType() {

        return type;
    }

    public boolean isSolved() {

        return isSolved;
    }

    public void solve() {

        isSolved = true;
    }
}