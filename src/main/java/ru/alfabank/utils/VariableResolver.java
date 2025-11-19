package ru.alfabank.utils;


public class VariableResolver {

    public static String getPropertyOrVariable(String value) {
        return new ru.alfabank.steps.BaseMethods().getPropertyOrStringVariableOrValue(value);
    }
}