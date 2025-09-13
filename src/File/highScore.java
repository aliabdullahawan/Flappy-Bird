package File;

import java.io.*;

public class highScore {

    private static final String FILE_NAME = "res/Score/HighScore.txt";
    public int HighScore;

    public void loadHighScore() {
        int highScore = 0;
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line = br.readLine();
            if (line != null) {
                highScore = Integer.parseInt(line.trim());
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.HighScore = highScore;
    }

    public void saveHighScore(double score) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            bw.write(Integer.toString((int)score));
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
