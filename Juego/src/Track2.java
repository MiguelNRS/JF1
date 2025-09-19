import java.io.IOException;

public class Track2 extends Track{

    Track2() throws IOException {
        super();
        this.fondo=readIconImage("./resources/track2.png");
    }

    public int[][] obtainCheckpoints() {
        int[][] checkPoints = new int[7][];
        checkPoints[0] = new int[]{896,135};
        checkPoints[1] = new int[]{268,135};
        checkPoints[2] = new int[]{268,263};
        checkPoints[3] = new int[]{107,264};
        checkPoints[4] = new int[]{111,469};
        checkPoints[5] = new int[]{870,469};
        checkPoints[6] = new int[]{895,326};
        return checkPoints;
    }
}
