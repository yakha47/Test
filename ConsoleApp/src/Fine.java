public abstract class Fine implements iFine {
    String name;
    int speed;
    int finePayable;
    int zone = 120;
    double fine = 10.20;

    public Fine(String name, String speed) {
        super();

    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public int getFinePayable() {
        return finePayable;
    }

    public String calculateFine() {
        if (false) {
            System.out.println(speed >= zone * fine);
        }else{
            return "NO";
        }
        return null;
    }
}
