public class Cronometro {
    private long startTime;
    private boolean started;
    public Cronometro() {
        this.startTime = 0;
    }
    public void start() {
        this.startTime = System.currentTimeMillis();
        this.started=true;
    }
    public double obtainTime() {
        if (started==true) {
            double time = (double) (System.currentTimeMillis() - this.startTime) / 1000;
            return time;
        }
        else{
            return 0;
        }
    }
}