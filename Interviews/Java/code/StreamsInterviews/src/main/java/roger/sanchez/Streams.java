package roger.sanchez;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class Streams {

    public Streams() {
        groupingBy();
        filter();
        zerosOnes();
    }

    public void groupingBy(){
        System.out.println("groupingBy");
        String name = "RoGeR Sanchez";
        String[] arrName = name.toLowerCase().split("");
        Map<String,Long> mapName =
                Arrays.stream(arrName).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        mapName.forEach((k, v) -> System.out.println(k + ": " + v));
        space();
    }

    public void filter() {
        System.out.println("FILTER");
        List<String> lstString = Stream.of("a", "b", "c").filter(s -> s.equals("b")).collect(Collectors.toList());
        Optional<String> optStringAny = lstString.stream().findAny();
        Optional<String> optStrFst = lstString.stream().findFirst();
        System.out.println(optStringAny.get());
        System.out.println(optStrFst.get());

        Integer[] nums = {1, 5, 3, 9, 7};
        Optional<Integer> optMax = Arrays.stream(nums).collect(Collectors.maxBy(Comparator.naturalOrder()));
        System.out.println(optMax.get());
        Optional<Integer> optMin = Arrays.stream(nums).collect(Collectors.minBy(Comparator.naturalOrder()));
        System.out.println(optMin.get());

        Stream<Integer> optSort = Arrays.stream(nums).sorted();
        optSort.forEach(System.out::println);

        System.out.println("-------------------------ToPartitioningBy----------------------------");
        Stream<String> stream2 = Stream.of("a","rasta","mexico","cch", "z");
        Map<Boolean, List<String>> map = stream2.collect(Collectors.partitioningBy(s -> s.length() > 2));
        map.forEach((k, v) -> System.out.println(k + " : " + v));

        List<List<String>> list = Arrays.asList(
                Arrays.asList("a"),
                Arrays.asList("b"));
        System.out.println(list);
        System.out.println(list
                .stream()
                .flatMap(lst -> lst.stream())
                .collect(Collectors.toList()));

        Stream<Integer> str = Stream.of(1,2,3,4,1,2,3,1,4,4,4,4);
        Map<Integer, Long> modaMap = str.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        modaMap.forEach((k, v) -> System.out.println(k + ": " + v));
        int moda = modaMap.entrySet().stream().max((e1, e2) -> e1.getValue().compareTo(e2.getValue())).get().getKey();
        System.out.println("Moda: " + moda);
    }

    private void zerosOnes() {
        int arr[] = { 1, 1, 0, 0, 0, 0, 1, 1 };

        /*
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                int temp = arr[index];
                arr[index] = arr[i];
                arr[i] = temp;
                index++;
            }
        }

         */
        int[] reverse = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).mapToInt(m -> m).toArray();
        System.out.println(Arrays.toString(reverse));
        System.out.println(Arrays.toString(arr));
    }

    private void space() {
        System.out.println("------------------------------------------------------------");
    }


}
