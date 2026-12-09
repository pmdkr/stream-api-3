package WTF.stream.mapInterface;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountTheElement {
    public static void main(String[] args){
        System.out.println("count the frequeancy of element in list");

        List<String> fruits=List.of("apple", "orange", "banana","apple","orange","apple","banana");


        Map<String, Long> fruitsMap = fruits.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(fruitsMap);


    }
}
