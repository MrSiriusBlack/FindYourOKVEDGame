package my.test.dto.okved;

import java.util.ArrayList;

public record Item(
        String code,
        String name,
        ArrayList<Item> items
) {
}