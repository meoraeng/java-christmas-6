package christmas.domain;

import java.util.Arrays;
import java.util.function.Predicate;

public enum Badges {
    STAR("별", (x)-> x > 5000 && x < 10000),
    TREE("트리", (x)-> x > 10000 && x < 20000),
    SANTA("산타", (x) -> x > 20000),
    NONE("", null);

    Badges(String name, Predicate<Integer> checkBeforePrice){
        this.name = name;
        this.checkBeforePrice = checkBeforePrice;
    }
    public final String name;
    public final Predicate<Integer> checkBeforePrice;

    public String getName() {
        return name;
    }

    public static Badges of(int beforePrice) {
        return Arrays.stream(values())
                .filter(b -> b.checkBeforePrice.test(beforePrice))
                .findAny()
                .orElse(NONE);
    }
}
