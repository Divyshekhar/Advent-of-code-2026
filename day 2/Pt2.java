
import java.nio.file.Files;
import java.nio.file.Path;

class Pt2{
    private static final String COLORS = "roygbv";

    public static long maxRearrangedDistance(String program) {
        int[] counts = new int[6];
        for (int i = 0; i < program.length(); i++) {
            int idx = COLORS.indexOf(program.charAt(i));
            if (idx != -1) {
                counts[idx]++;
            }
        }

        int currentIdx = 0; // 'r'
        long total = 0;

        while (true) {
            int bestIdx = -1;
            int bestDist = 0;

            for (int candidateIdx = 0; candidateIdx < 6; candidateIdx++) {
                if (counts[candidateIdx] == 0) {
                    continue;
                }
                int dist = ((candidateIdx - currentIdx + 5) % 6) + 1;
                if (dist > bestDist) {
                    bestDist = dist;
                    bestIdx = candidateIdx;
                }
            }

            if (bestIdx == -1) {
                break;
            }

            total += bestDist;
            currentIdx = bestIdx;
            counts[bestIdx]--;
        }

        return total;
    }

    public static void main(String[] args) throws Exception {
        String input = Files.readString(Path.of("input.txt"));
        System.out.println("Total distance: " + maxRearrangedDistance(input));
    }
   
}