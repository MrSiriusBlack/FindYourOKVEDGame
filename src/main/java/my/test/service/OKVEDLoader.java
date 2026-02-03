package my.test.service;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.net.URI;

public class OKVEDLoader {

    public void load(String url, String fileName) {
        var uri = URI.create(url);
        var file = new File(fileName);
        try {
            FileUtils.copyURLToFile(uri.toURL(), file);
            int a = 1;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}