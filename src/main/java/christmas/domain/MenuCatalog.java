package christmas.domain;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public enum MenuCatalog {
    MAIN(Map.of(
            "티본스테이크", 55000,
            "바비큐", 54000,
            "해산물파스타", 35000,
            "크리스마파스타", 25000
    )),
    DESSERT(Map.of(
            "초코케이크",15000,
            "아이스크",5000
    )),
    DRINK(Map.of(
            "제로콜라",3000,
            "레드와인",60000,
            "샴페인",25000
    )),
    APPETIZER(Map.of(
            "양송이수프",6000,
            "타파스",5500,
            "시저샐러",8000
    ));

    private final Map<String,Integer> menus;

    MenuCatalog(Map<String,Integer> menus){
        this.menus = menus;
    }

    public boolean isValidMenu(String name) {
        return menus.containsKey(name);
    }

    public int getPrice(String name) {
        if (isValidMenu(name)) {
            return menus.get(name);
        }
        return 0;
    }

//    @Override
//    public String toString(){ // List 각각의 요소를 Map
//        return menus.stream()
//                .map((m) ->  m.keySet().stream().map(v -> v + "-" + m.get(v)).collect(Collectors.joining())) // ["양송이 스프", ]
//                .collect(Collectors.joining(", "));
//    }
}
