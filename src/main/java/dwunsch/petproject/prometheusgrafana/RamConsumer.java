package dwunsch.petproject.prometheusgrafana;

import java.util.ArrayList;
import java.util.List;

public class RamConsumer {
    List<String> storage = new ArrayList<>();

    public void consumeRam(long it) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 150; i++) {
            sb.append("hello");
        }
        String result = sb.toString();
        for (long i = 0; i < it; i++) {
            storage.add(result);
        }
    }

    public void clearRam() {
        storage.clear();
    }
}
