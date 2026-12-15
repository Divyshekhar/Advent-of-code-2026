
import java.nio.file.Files;
import java.nio.file.Path;

class Pt2 {

    private static final String COLORS = "roygbv";

    public static int maxRearrange(String program) {
        int[] count = new int[6];
        for (int i = 0; i < program.length(); i++) {
            int idx = COLORS.indexOf(program.charAt(i));
            if (idx != -1) {
                count[idx]++;
            }
        }
        int currentIdx = 0;
        int total = 0;
        while (true) {
            int bestIdx = -1;
            int bestDist = 0;
            for(int candidate = 0; candidate < 6; candidate++){
                if(count[candidate] == 0) continue;
                int distance = (candidate - currentIdx + 6) % 6;
                if(distance == 0) distance = 6;
                if(distance>bestDist){
                    bestDist = distance;
                    bestIdx = candidate;
                }
            }
            if(bestIdx == -1){
                break;
            }
            total += bestDist;
            currentIdx = bestIdx;
            count[bestIdx]--;
        }
        return total;

    }

    public static void main(String[] args) throws Exception {
        String input = Files.readString(Path.of("input.txt"));
        int answer = maxRearrange(input);
        System.out.println("the answer is :" + answer);
    }
}
