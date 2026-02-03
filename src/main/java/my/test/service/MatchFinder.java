package my.test.service;

import my.test.dto.MatchResponse;

import java.util.List;
import java.util.Map;

public class MatchFinder {

    public MatchResponse find(String number, Map<String, String> okvedSearchingMap) {
        var okvedKeys = okvedSearchingMap.keySet();
        MatchResponse result = new MatchResponse(0, "");
        for (int n = 6; n > 0; --n) {
            String subnumber = number.substring(number.length() - n);
            List<String> resultList = okvedKeys.stream()
                    .filter(s -> s.contains(subnumber))
                    .toList();
            if (!resultList.isEmpty()) {
                result.setMatchLength(n);
                result.setCode(okvedSearchingMap.get(resultList.getFirst()));
                break;
            }
        }
        return result;
    }
}