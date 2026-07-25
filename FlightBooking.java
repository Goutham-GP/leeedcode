public class FlightBooking {
    public static void main(String[] args) {
        int[][] bookings = {
            {1, 2, 10},
            {2, 3, 20},
            {2, 5, 25}
        };

        int n = 5;
        int[] seats = new int[n];

        for (int i = 0; i < bookings.length; i++) {
            int first = bookings[i][0];
            int last = bookings[i][1];
            int seat = bookings[i][2];

            for (int j = first - 1; j < last; j++) {
                seats[j] += seat;
            }
        }

        for (int x : seats)
            System.out.print(x + " ");
    }
} 