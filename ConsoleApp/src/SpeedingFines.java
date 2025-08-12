public class SpeedingFines extends Fine{

    public SpeedingFines(String name, String speed) {
        super(name, speed);
    }

    @Override
    public String PrintFine() {
        System.out.println("*********************************");
        System.out.println("PERSON: " + getName());
        System.out.println("SPEED: " + getSpeed());
        System.out.println("FINE PAYABLE: " + getFinePayable());
        System.out.println("*********************************");;
        return getName() + getSpeed() + getFinePayable();


    }
}
