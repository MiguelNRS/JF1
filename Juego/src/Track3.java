import java.io.IOException;

public class Track3 extends Track{

    Track3() throws IOException {
        super();
        this.fondo=readIconImage("./resources/track3.png");
    }

    public int[][] obtainCheckpoints() {
        int[][] checkPoints = new int[9][];
        checkPoints[0] = new int[]{110,130};
        checkPoints[1] = new int[]{905,130};
        checkPoints[2] = new int[]{905,479};
        checkPoints[3] = new int[]{640,479};
        checkPoints[4] = new int[]{640,294};
        checkPoints[5] = new int[]{380,294};
        checkPoints[6] = new int[]{380,479};
        checkPoints[7] = new int[]{110,479};
        checkPoints[8] = new int[]{110,300};
        return checkPoints;
    }
}
