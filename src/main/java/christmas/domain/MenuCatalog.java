package christmas.domain;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public enum MenuCatalog {
    MAIN(List.of(
            Map.of("티본스테이크", 55000),
            Map.of("바비큐", 54000),
            Map.of("해산물파스타", 35000),
            Map.of("크리스마파스타", 25000)
    )),
    DESSERT(List.of(
            Map.of("초코케이크",15000),
            Map.of("아이스크",5000)
    )),
    DRINK(List.of(
            Map.of("제로콜라",3000),
            Map.of("레드와인",60000),
            Map.of("샴페인",25000)
    )),
    APPETIZER(List.of(
            Map.of("양송이수프",6000),
            Map.of("타파",5500),
            Map.of("시저샐러",8000)
    ));

    private final List<Map<String,Integer>> menus;

    MenuCatalog(List<Map<String,Integer>> menus){
        this.menus = menus;
    }

    public boolean isValidMenu(String name) {
        boolean value = false;
        for(Map<String,Integer> menu : menus) {
            if (menu.containsKey(name)) {
                value = true;
                break;
            }
        }
        return value;
    }

//    @Override
//    public String toString(){ // List 각각의 요소를 Map
//        return menus.stream()
//                .map((m) ->  m.keySet().stream().map(v -> v + "-" + m.get(v)).collect(Collectors.joining())) // ["양송이 스프", ]
//                .collect(Collectors.joining(", "));
//    }
}
