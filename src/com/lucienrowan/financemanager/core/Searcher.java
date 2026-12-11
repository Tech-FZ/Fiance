package com.lucienrowan.financemanager.core;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.Map;

public class Searcher {
    public <T> T searchInList(LinkedList<T> list, Map<String, Object> criteria)
            throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        for (int i = 0; i < list.size(); i++ ) {
            T item = list.get(i);

            for (Map.Entry<String, Object> entry : criteria.entrySet()) {
                Class itemClass = item.getClass();
                Method method = itemClass.getDeclaredMethod(entry.getKey());
                Object invoke = method.invoke(item);

                if (invoke.getClass() == itemClass) {

                }
            }
        }

        return null;
    }
}
