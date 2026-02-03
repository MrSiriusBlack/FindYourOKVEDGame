package my.test.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PhoneNormalizerResponse {
        boolean isValid;
        String phoneNumber;
        String error;
}