package my.test.service;

import my.test.dto.MatchResponse;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MatchFinderTest {

    private final MatchFinder matchFinder = new MatchFinder();
    private final Map<String, String> okvedSearchingMap = Map.of(
            "011111", "01.11.11",
            "013753", "01.37.53"
    );

    @Test
    void find_findFullMatch() {
        var expectedResult = new MatchResponse(6, "01.11.11");
        var result = matchFinder.find("+79857011111", okvedSearchingMap);
        assertEquals(expectedResult, result);
    }

    @Test
    void find_findPartialMatch() {
        var expectedResult = new MatchResponse(2, "01.37.53");
        var result = matchFinder.find("+79857054737", okvedSearchingMap);
        assertEquals(expectedResult, result);
    }

    @Test
    void find_findNoMatch() {
        var expectedResult = new MatchResponse(0, "");
        var result = matchFinder.find("+79857024624", okvedSearchingMap);
        assertEquals(expectedResult, result);
    }
}