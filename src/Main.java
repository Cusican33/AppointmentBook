public class Main
{
    public static void main(String[] args) {
        boolean[][] schedule = new boolean[8][60];
        AppointmentBook b = new AppointmentBook(schedule);
        int period = 2;
        while (period < 5) {
            System.out.println("period: " + period);
            b.printPeriod(period);
            period++;

        }
    }
}
