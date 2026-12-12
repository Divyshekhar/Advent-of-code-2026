
import java.nio.file.Files;
import java.nio.file.Path;

class Pt1{
    public static void main(String[] args) throws Exception{
        String colors = "roygbv";
        String input = Files.readString(Path.of("input.txt"));
        int currentPos = 0;
        int totalDistance = 0;
        for(char instruction : input.toCharArray()){
            int currentIndex = (int) currentPos % 6;
            int targetIndex = colors.indexOf(instruction);

            int distance = (targetIndex - currentIndex + 6) % 6;
            if(distance == 0) distance = 6;

            totalDistance += distance;
            currentPos += distance;
        }
        System.out.println(totalDistance);
    }
}