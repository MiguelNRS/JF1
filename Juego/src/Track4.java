import java.io.IOException;

public class Track4 extends Track{

    Track4() throws IOException {
        super();
        this.fondo=readIconImage("./resources/track4.png");
    }

    public int[][] obtainCheckpoints() {
        int[][] checkPoints = new int[11][];
        checkPoints[0] = new int[]{106,132};
        checkPoints[1] = new int[]{395,132};
        checkPoints[2] = new int[]{395,313};
        checkPoints[3] = new int[]{552,313};
        checkPoints[4] = new int[]{552,132};
        checkPoints[5] = new int[]{710,132};
        checkPoints[6] = new int[]{710,260};
        checkPoints[7] = new int[]{894,260};
        checkPoints[8] = new int[]{894,470};
        checkPoints[9] = new int[]{106,470};
        checkPoints[10] = new int[]{106,300};
        return checkPoints;
    }
}
