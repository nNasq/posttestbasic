package postestbasic;

public class ScoreAnalyzer {
    
    public String hasilKlasifikasi(int[] skor) {
        if (skor == null || skor.length == 0) {
            return "Poor";
        }

        int total = 0;

        int count = skor.length; 

        for (int score : skor) {
            if (score < 0 || score > 100) {
                total += 0;
            } else {
                total += score;
            }
        }

        double avg = (double) total / count;

        if (avg >= 85) {
            return "Excellent";
        } else if (avg >= 70) {
            return "Good";
        } else if (avg >= 50) {
            return "Fair";
        } else {
            return "Poor";
        }
    }
}
