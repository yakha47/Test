//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    //Declaring & initialising Arrays.
        String[] months={"Jan", "Feb", "Mar"};
        String[] cities={"JHB", "DBN", "CTN", "PE"};
        String[][] speedingFines={
                {"128km", "135km", "139km"},
                {"155km", "129km", "175km"},
                {"129km", "130km", "185km"},
                {"195km", "155km", "221km"}
        };
        System.out.println("***********************************************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("***********************************************************");

        for(int i =0; i < months.length; i++) {
            System.out.print("\t\t\t\t" + months[i]);
            System.out.println();

            for(int u =0; u < cities.length; u++){
                System.out.println(cities[u] + "\t\t\t");
                System.out.print(speedingFines[1][2]);
            }
            System.out.println();
        }
        System.out.println("***********************************************************");
        System.out.println("SPEEDING FINES STATISTICS");
        System.out.println("***********************************************************");


        System.out.println("Maximum speed captured: ");
        System.out.println("Minimum speed captured: ");
        System.out.println("***********************************************************");
    }
}