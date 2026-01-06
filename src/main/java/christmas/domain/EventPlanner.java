package christmas.domain;

import java.util.List;

public class EventPlanner {
    private List<Integer> specialDays;

    public EventPlanner() {
        specialDays = List.of(3,10,17,24,25,31);
    }

    public int calculateEventPrice(int date, int mainCount, int dessertCount) {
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

        return total;
    }

    public boolean isSpecialDay(int date) {
        return specialDays.contains(date);
    }

    public boolean isWeekend(int date) {
        return date % 7 == 1 || date % 7 == 2;
    }

    public int calculateDDayDiscountPrice(int date) {
        return 1000 + 100 * (date-1);
    }

    public int calculateWeekendDiscountPrice(int mainCount) {
        return 2023 * mainCount;
    }

    public int calculateWeekdaysDiscountPrice(int dessertCount) {
        return 2023 * dessertCount;
    }
}
