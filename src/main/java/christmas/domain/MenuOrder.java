package christmas.domain;

import christmas.constants.ErrorMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class MenuOrder {
    private final Map<String, Integer> order = new HashMap<>(); // <메뉴, 가격>

    public MenuOrder(List<String> inputOrders){
        for(String inputOrder : inputOrders) {
            validate(inputOrder);
            String[] arr = inputOrder.split("-");
            order.put(arr[0], Integer.parseInt(arr[1]));
        }

        boolean isAllDrink = order.keySet().stream()
                .allMatch(MenuCatalog.DRINK::isValidMenu);

        if (isAllDrink) {
           throw new IllegalArgumentException(ErrorMessage.INVALID_ORDER_ERROR.getMessage());
        }
    }

    public int calcAmount() {
        return order.keySet().stream()
                .mapToInt((m)->askPrice(m) * order.get(m))
                .sum();
    }

    private int askPrice(String name) {
        return Stream.of(MenuCatalog.values())
                .mapToInt(m -> m.getPrice(name))
                .sum();
    }

    private void validate(String input) {
        if(input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.BLANK_INPUT_ERROR.getMessage());
        }
    }

}
