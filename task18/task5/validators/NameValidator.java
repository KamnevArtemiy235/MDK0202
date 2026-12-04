package prac18.task5.validators;

import prac18.task5.exceptions.ValidateException;
import prac18.task5.exceptions.ValidateNameException;

public class NameValidator implements Validator {
    @Override
    public void validate(final String value) throws ValidateException {
        if (value == null || value.isEmpty()) {
            throw new ValidateNameException("Имя не должно быть пустым");
        }
    }
}