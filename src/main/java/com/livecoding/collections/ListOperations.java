package com.livecoding.collections;

import java.util.List;
import java.util.Map;

public interface ListOperations {

    <T> List<T> removeDuplicates(List<T> elements);

    <T> Map<T, Integer> countOccurrences(List<T> elements);

    <T> List<T> findDuplicates(List<T> elements);
}
