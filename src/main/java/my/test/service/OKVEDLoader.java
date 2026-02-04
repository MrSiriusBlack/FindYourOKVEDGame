package my.test.service;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.net.URI;

public class OKVEDLoader {

    /**
     * Загружает справочник ОКВЭД из GitHub
     * @param url адрес справочника
     * @param fileName имя файла для сохранения
     */
    public void load(String url, String fileName) {
        var uri = URI.create(url);
        var file = new File(fileName);
        try {
            FileUtils.copyURLToFile(uri.toURL(), file);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}