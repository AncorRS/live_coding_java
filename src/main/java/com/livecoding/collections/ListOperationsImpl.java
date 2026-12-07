package com.livecoding.collections;

import java.util.*;
import java.util.stream.Collectors;

public class ListOperationsImpl implements ListOperations {

    @Override
    public <T> List<T> removeDuplicates(List<T> elements) {
        //DEVOLVIENDO LIST TAL COMO NOS PIDEN
//        List<T> noRepeated = new ArrayList<>();
//        for(T a : elements){
//            if(!noRepeated.contains(a)){
//                noRepeated.add(a);
//            }
//        }
//        return noRepeated;


        //SI QUISIERAMOS USAR SET, HACEMOS LA CONVERSION AL FINAL
//        Set<T> noRepeated = new LinkedHashSet<>();
//        for(T a : elements){
//            if(!noRepeated.contains(a)){
//                noRepeated.add(a);
//            }
//        }
//        return new ArrayList<>(noRepeated);

        return elements.stream().distinct().toList();

        //throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public <T> Map<T, Integer> countOccurrences(List<T> elements) {
        //USANDO MAP NORMAL
//        Map<T, Integer> repesM = new HashMap<>();
//
//        for(T a : elements){
//            if(repesM.containsKey(a)){
//                int i = repesM.get(a) + 1;
//                repesM.put(a, i);
//            }else{
//                repesM.put(a, 1);
//            }
//        }
//
//        return repesM;


        //USANDO getOrDefault()
//        // Create a map to count occurrences
//        Map<T, Integer> repesM = new HashMap<>();
//
//        for (T a : elements) {
//
//            // Get the current count or zero, then increment it
//            repesM.put(a, repesM.getOrDefault(a, 0) + 1);
//        }
//
//        return repesM;

        //USANDO STREAMS CON GROUPINGBY()
        //HAY QUE CONVERTIR A INTEGER AL FINAL CON SUMMINGINT()
//        return elements.stream()
//                .collect(Collectors.groupingBy(
//                        element -> element, Collectors.summingInt(element -> 1)
//                ));

        //USANDO TOMAP
        return elements.stream()
                // Group elements into a Map and add their occurrence counts
                .collect(Collectors.toMap(
                        element -> element,
                        element -> 1,
                        Integer::sum
                ));

    }

    @Override
    public <T> List<T> findDuplicates(List<T> elements) {

        List<T> repes = new ArrayList<>();
        List<T> repeated = new ArrayList<>();
        for(T a : elements){
            //repes.add(a);
            if(repes.contains(a)){
                //repeated.add(a);

                if(!repeated.contains(a)){
                    repeated.add(a);
                }

            }else{
                repes.add(a);
            }

        }

        return repeated;
        //throw new UnsupportedOperationException("Not implemented yet");
    }
}
