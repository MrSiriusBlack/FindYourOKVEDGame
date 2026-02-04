package my.test.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import my.test.dto.okved.Item;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class OKVEDParser {

    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Преобразует справочник ОКВЭД Json -> Map
     * @param fileName имя файл справочника
     * @return Структура, содержащая коды и наименования ОКВЭД
     */
    public Map<String, String> parse(String fileName) {

        Map<String, String> okvedMap = new HashMap<>();

        try {
            Item[] root = mapper.readValue(new File(fileName), Item[].class);
            Arrays.stream(root).forEach(item -> parseItem(item, okvedMap));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return okvedMap;
    }

    private void parseItem(Item item, Map<String, String> okvedMap) {

        if (item.items() != null) {
            item.items().forEach(childItem -> parseItem(childItem, okvedMap));
        } else {
            okvedMap.put(item.code(), item.name());
        }
    }
}