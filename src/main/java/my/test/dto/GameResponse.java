package my.test.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import my.test.dto.okved.Okved;

@Getter
@Setter
@ToString
public class GameResponse {
    private boolean success;
    private String phone;
    private String error;
    private int matchLength;
    private Okved okved;
}