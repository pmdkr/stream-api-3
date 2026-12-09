package WTF.stream.Collection;
import java.util.*;
import java.util.stream.Collectors;

public class FindDuplicateElement {
    public static void main(String[] args){
        System.out.println("find duplicate element in list");

        List<Integer> list= List.of(1,2,3,4,5,6,4,3,2,2,2,1);


//        Set<Integer> duplicates= list.stream()
//                .filter(n->Collections.frequency(list,n)>1)
//                .collect(Collectors.toSet());
//
//        System.out.println(duplicates);

        Set<Integer> seen= new HashSet<>();

        Set<Integer> duplicates=list.stream()
                .filter(n->!seen.add(n))
                .collect(Collectors.toSet());

        System.out.println(duplicates);


    }


}
