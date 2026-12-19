private static final String COLOURS = "roygbv";

void main() {
    String input = readInput();

    IO.println("Part 1: " + solvePart1(input));
    IO.println("Part 2: " + solvePart2(input));
}

private static String readInput() {
    File file = new File("2026/input/Day02.txt");

    try (Scanner sc = new Scanner(file)) {
        return sc.next();
    } catch (FileNotFoundException e) {
        throw new RuntimeException("Could not read puzzle input", e);
    }
}

// -------------------------
// Part 1
// -------------------------

private static int solvePart1(String input) {
    int distance = 0;
    char currentPosition = 'r';

    for (int i = 0; i < input.length(); i++) {
        char nextPosition = input.charAt(i);

        distance += calculateDistance(
                currentPosition,
                nextPosition
        );

        currentPosition = nextPosition;
    }

    return distance;
}

// -------------------------
// Part 2
// -------------------------

private static int solvePart2(String input) {
    List<Character> instructions = new ArrayList<>();

    for (char instruction : input.toCharArray()) {
        instructions.add(instruction);
    }

    int distance = 0;
    char currentPosition = 'r';

    while (!instructions.isEmpty()) {

        char bestInstruction = instructions.getFirst();
        int bestDistance = calculateDistance(
                currentPosition,
                bestInstruction
        );

        for (char instruction : instructions) {
            int candidateDistance = calculateDistance(
                    currentPosition,
                    instruction
            );

            if (candidateDistance > bestDistance) {
                bestDistance = candidateDistance;
                bestInstruction = instruction;
            }
        }

        distance += bestDistance;
        currentPosition = bestInstruction;

        instructions.remove(
                Character.valueOf(bestInstruction)
        );
    }

    return distance;
}

private static int calculateDistance(char current, char next) {
    int currentIndex = COLOURS.indexOf(current);
    int nextIndex = COLOURS.indexOf(next);

    if (currentIndex < nextIndex) {
        return nextIndex - currentIndex;
    } else {
        return (COLOURS.length() - currentIndex) + nextIndex;
    }
}
