import java.io.IOException;

public class Track1 extends Track{

    Track1() throws IOException {
        super();
        this.fondo=readIconImage("./resources/track1.png");
    }

    public int[][] obtainCheckpoints() {
        int[][] checkPoints = new int[5][];
        checkPoints[0] = new int[]{111,133};
        checkPoints[1] = new int[]{900,133};
        checkPoints[2] = new int[]{900,471};
        checkPoints[3] = new int[]{107,471};
        checkPoints[4] = new int[]{107,299};
        return checkPoints;
    }
}
