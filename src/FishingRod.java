public class FishingRod {
    private int level;

    public FishingRod() {
        level = 1;
    }

    public int getRodLevel() {
        return level;
    }

    public String getRodType() {
        if (level == 1) {
            return "Basic Rod";
        }
        if (level == 2) {
            return "Steady Rod";
        }
        if (level == 3) {
            return "Reinforced Rod";
        }
        if (level == 4) {
            return "Lucky Rod";
        }
        if (level == 5) {
            return "Kraken Rod";
        }
        return "";
    }

    public void setRodLevel(int level) {
        this.level = level;
    }
}
