import java.util.*;

class FiniteAutomataSimulator {
    private Set<String> states;
    private Set<Character> alphabet;
    private String startState;
    private Set<String> finalStates;
    private Map<String, Map<Character, String>> transitions;

    public FiniteAutomataSimulator() {
        states = new HashSet<>();
        alphabet = new HashSet<>();
        finalStates = new HashSet<>();
        transitions = new HashMap<>();
    }

    // Define states
    public void setStates(String[] statesArr) {
        for (String s : statesArr) states.add(s);
    }

    // Define alphabet
    public void setAlphabet(String symbols) {
        for (char c : symbols.toCharArray()) alphabet.add(c);
    }

    // Define start state
    public void setStartState(String state) {
        startState = state;
    }

    // Define final states
    public void setFinalStates(String[] finalStatesArr) {
        for (String s : finalStatesArr) finalStates.add(s);
    }

    // Define transitions
    public void addTransition(String fromState, char symbol, String toState) {
        transitions.putIfAbsent(fromState, new HashMap<>());
        transitions.get(fromState).put(symbol, toState);
    }

    // Print transition table
    public void printTransitions() {
        System.out.println("\nTransition Table:");
        System.out.println("State\t| Input -> Next State");
        System.out.println("---------------------------");
        for (String state : states) {
            System.out.print(state + "\t| ");
            if (transitions.containsKey(state)) {
                for (char symbol : alphabet) {
                    String next = transitions.get(state).get(symbol);
                    if (next != null) System.out.print(symbol + "->" + next + " ");
                    else System.out.print(symbol + "->- ");
                }
            } else {
                for (char symbol : alphabet) {
                    System.out.print(symbol + "->- ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Step-by-step execution
    public boolean processString(String input) {
        String currentState = startState;
        System.out.println("Step-by-Step Execution:");
        System.out.println("Start at state: " + currentState);

        for (char c : input.toCharArray()) {
            System.out.println("Reading symbol: " + c);
            if (transitions.containsKey(currentState) && transitions.get(currentState).containsKey(c)) {
                currentState = transitions.get(currentState).get(c);
                System.out.println("Transitioned to state: " + currentState);
            } else {
                System.out.println("No transition found. String rejected.");
                return false;
            }
        }

        if (finalStates.contains(currentState)) {
            System.out.println("String accepted! Ended at final state: " + currentState);
            return true;
        } else {
            System.out.println("String rejected. Ended at non-final state: " + currentState);
            return false;
        }
    }

    // Main program menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FiniteAutomataSimulator fa = new FiniteAutomataSimulator();

        System.out.println("Enter states (comma separated, e.g., q0,q1,q2):");
        fa.setStates(sc.nextLine().split(","));

        System.out.println("Enter alphabet symbols (e.g., 01):");
        fa.setAlphabet(sc.nextLine());

        System.out.println("Enter start state:");
        fa.setStartState(sc.nextLine());

        System.out.println("Enter final states (comma separated):");
        fa.setFinalStates(sc.nextLine().split(","));

        System.out.println("Enter number of transitions:");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Enter transition " + (i + 1) + " (format: fromState symbol toState):");
            String[] trans = sc.nextLine().split(" ");
            fa.addTransition(trans[0], trans[1].charAt(0), trans[2]);
        }

        // Print the transition table
        fa.printTransitions();

        System.out.println("Enter input string to test:");
        String input = sc.nextLine();
        fa.processString(input);

        sc.close();
    }
}
