public class Code12 {
    public static void main(String[] args) {

        int usage = 65;
        double charge = 0;
        double rebate = 0;
        double levy = 0;
        double total;

        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28)
                     + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        }

        if (usage > 60) {
            levy = charge * 12 / 100;
        }

        total = charge + levy - rebate;

        System.out.println("Usage: " + usage + " kL");
        System.out.println("Usage Charge: Rs " + charge);
        System.out.println("Rebate: Rs " + rebate);
        System.out.println("Levy (12%): Rs " + levy);
        System.out.println("Total Bill: Rs " + total);
    }
}
