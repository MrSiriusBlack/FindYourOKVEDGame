package my.test.service;

import my.test.dto.GameResponse;
import my.test.dto.okved.Okved;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class GameProcessor {

    private final PhoneNormalizer phoneNormalizer = new PhoneNormalizer();
    private final OKVEDLoader okvedLoader = new OKVEDLoader();
    private final OKVEDParser okvedParser = new OKVEDParser();
    private final MatchFinder matchFinder = new MatchFinder();

    private final String URL = "https://raw.githubusercontent.com/bergstar/testcase/refs/heads/master/okved.json";
    private final String FILE_NAME = "okved.json";

    /**
     * Основной метод. Получает справочник ОКВЭД и телефон для игры.
     * Для выхода из игры команда 'exit'
     */
    public void process() {

        okvedLoader.load(URL, FILE_NAME);

        Map<String, String> okvedMap = okvedParser.parse(FILE_NAME); // Код ОКВЭД, Наименование

        Map<String, String> okvedSearchingMap = toSearchingMap(okvedMap); // Код поиска, Код ОКВЭД

        var scanner = new Scanner(System.in);
        System.out.print("Enter telephone number: ");
        String phoneNumber = scanner.nextLine();
        while (!phoneNumber.equalsIgnoreCase("exit")) {
            var normalizedNumber = phoneNormalizer.normalize(phoneNumber);
            var gameRespone = new GameResponse();
            if (normalizedNumber.isValid()) {
                var matchOkved = matchFinder.find(phoneNumber, okvedSearchingMap);
                if (matchOkved.getMatchLength() > 0) {
                    gameRespone = createGameResponse(
                    true,
                    null,
                    matchOkved.getMatchLength(),
                    normalizedNumber.getPhoneNumber(),
                    new Okved(matchOkved.getCode(), okvedMap.get(matchOkved.getCode())));
                } else {
                    gameRespone= createGameResponse(
                            false,
                            "Phone number mismatch",
                    0,
                    normalizedNumber.getPhoneNumber(),
                    null);
                }
            } else {
                gameRespone = createGameResponse(
                        false, normalizedNumber.getError(), 0 ,null, null);
            }

            System.out.println(gameRespone);

            System.out.print("Enter telephone number: ");
            phoneNumber = scanner.nextLine();
        }
        scanner.close();
    }

    private Map<String, String> toSearchingMap(Map<String, String> map) {
        Map<String, String> searchingMap = new TreeMap<>();
        for (var entry : map.entrySet()) {
            searchingMap.put(entry.getKey().replaceAll("\\.", ""), entry.getKey());
        }
        return searchingMap;
    }

    private GameResponse createGameResponse(
            boolean success, String error, int matchLength, String phoneNumber, Okved okved) {
        var response = new GameResponse();
        response.setSuccess(success);
        response.setError(error);
        response.setMatchLength(matchLength);
        response.setPhone(phoneNumber);
        response.setOkved(okved);
        return response;
    }

}