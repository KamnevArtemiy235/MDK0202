package prac18.task5.validators;

import prac18.task5.exceptions.ValidateException;

public interface Validator {
    void validate(String value) throws ValidateException;
}