package christmas.domain;

import java.util.List;

public class EventPlanner {
    private List<Integer> specialDays;
    private int beforePrice;

    public EventPlanner(int beforePrice) {
        specialDays = List.of(3,10,17,24,25,31);
        this.beforePrice = beforePrice;
    }

    public int calculateEventPrice(int date, int mainCount, int dessertCount) {
        if(beforePrice < 10000) {
            return 0;
        }

        int total = calculateDDayDiscountPrice(date);

        if(isSpecialDay(date)) {
            total += 1000;
        }

        if(isWeekend(date)){
            total += calculateWeekendDiscountPrice(mainCount);
        }

        if(!isWeekend(date)){
            total += calculateWeekdaysDiscountPrice(dessertCount);
        }

        if(beforePrice > 120000) {
            total += 25000;
        }

        return total;
    }

    public boolean isSpecialDay(int date) {
        return specialDays.contains(date);
    }

    public boolean isWeekend(int date) {
        return date % 7 == 1 || date % 7 == 2;
    }

    public int calculateDDayDiscountPrice(int date) {
        if(beforePrice < 10000) {
            return 0;
        }

        return 1000 + 100 * (date-1);
    }

    public int calculateWeekendDiscountPrice(int mainCount) {
        if(beforePrice < 10000) {
            return 0;
        }

        return 2023 * mainCount;
    }

    public int calculateWeekdaysDiscountPrice(int dessertCount) {
        if(beforePrice < 10000) {
            return 0;
        }

        return 2023 * dessertCount;
    }
}
