
class Solution {
    public int dayOfYear(String date) {
        String[] a = date.split("-");

        int year = Integer.parseInt(a[0]);
        int month = Integer.parseInt(a[1]);
        int day = Integer.parseInt(a[2]);

        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            days[1] = 29;
        }

        for (int i = 0; i < month - 1; i++) {
            day += days[i];
        }

        return day;
    }
}
