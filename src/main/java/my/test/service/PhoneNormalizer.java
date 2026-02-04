package my.test.service;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import my.test.dto.PhoneNormalizerResponse;

public class PhoneNormalizer {

    /**
     * Нормализует переданный номер телефона, если это возможно
     * @param number номер телефона
     * @return номер в нормализованном виде
     */
    public PhoneNormalizerResponse normalize(String number) {
        var phoneUtil = PhoneNumberUtil.getInstance();
        Exception parseException = null;
        String normalizedNumber =  null;
        try {
            var numberProto = phoneUtil.parse(number, "RU");
            normalizedNumber = phoneUtil.format(numberProto, PhoneNumberUtil.PhoneNumberFormat.E164);
        } catch (NumberParseException numberParseException) {
            parseException = numberParseException;
        }
        if (parseException == null) { // Парсинг без ошибок
            return validateNumber(normalizedNumber);
        }
        return createResponse(false, parseException.getMessage());
    };

    private PhoneNormalizerResponse validateNumber(String number) {
        if (number.length() != 12) {
            return createResponse(false, "The string supplied has incorrect length");
        }
        if (number.charAt(2) != '9') {
            return createResponse(false, "The string supplied has incorrect number");
        }
        return createResponse(true, number);
    }

    private PhoneNormalizerResponse createResponse(boolean isValid, String message) {
        var response = new PhoneNormalizerResponse();
        response.setValid(isValid);
        if (isValid) {
            response.setPhoneNumber(message);
        } else {
            response.setError(message);
        }

        return response;
    }
}