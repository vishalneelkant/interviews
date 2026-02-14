package org.vishal.interview.tothenew;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashmapProblem {

    public static void main(String[] args) {
        Map<Key, String> map = new HashMap<>();
        map.put(new Key("key1"), "Value1");
        map.put(new Key("key2"), "Value2");
        map.put(new Key("key3"), "Value3");

        System.out.println(map.get(new Key("key1")));
    }

    static class Key {
        String key;

        Key(String key) {
            this.key = key;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Key key1)) {
                return false;
            }
            return Objects.equals(key, key1.key);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(key);
        }
    }
}
