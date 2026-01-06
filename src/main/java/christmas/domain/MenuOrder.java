package christmas.domain;

import christmas.constants.ErrorMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MenuOrder {
    private final Map<String, Integer> order = new HashMap<>(); // <메뉴, 가격>

    public MenuOrder(List<String> inputOrders){
        for(String inputOrder : inputOrders) {
            validate(inputOrder);
            try {
                String[] arr = inputOrder.split("-");
                order.put(arr[0], Integer.parseInt(arr[1]));
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_ORDER_ERROR.getMessage());
            }
        }

        boolean isAllDrink = order.keySet().stream()
                .allMatch(MenuCatalog.DRINK::isValidMenu);

        boolean isAllValidNames = order.keySet().stream()
                .allMatch(this::checkValidAll);

        boolean isAllValidCount = order.values().stream()
                .allMatch(c -> c >= 1);

        boolean isAllUnique = inputOrders.size() == order.size();

        boolean underTwenty = order.values().stream()
                .mapToInt(Integer::intValue)
                .sum() <= 20;

        if (isAllDrink || !isAllValidNames || !isAllValidCount || !isAllUnique || !underTwenty) {
           throw new IllegalArgumentException(ErrorMessage.INVALID_ORDER_ERROR.getMessage());
        }


    }

    public int countMain(){
        return order.keySet().stream()
                .filter(MenuCatalog.MAIN::isValidMenu)
                .mapToInt(order::get)
                .sum();
    }
    public int countDessert(){
        return order.keySet().stream()
                .filter(MenuCatalog.DESSERT::isValidMenu)
                .mapToInt(order::get)
                .sum();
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
    private boolean checkValidAll(String name) {
        return Stream.of(MenuCatalog.values())
                .anyMatch(m -> m.isValidMenu(name));
    }

    private void validate(String input) {
        if(input.isEmpty()) {
            throw new IllegalArgumentException(ErrorMessage.BLANK_INPUT_ERROR.getMessage());
        }
    }

    @Override
    public String toString(){ // List 각각의 요소를 Map
        return order.keySet().stream()
                .map((m) ->  m + " " + order.get(m) + "개")
                .collect(Collectors.joining("\n"));
    }
}
