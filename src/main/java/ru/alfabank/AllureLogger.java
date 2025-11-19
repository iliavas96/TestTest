package ru.alfabank;

import io.qameta.allure.Allure;

public class AllureLogger {
    public static void info(String message) {
        Allure.addAttachment("Лог", "text/plain", message);
        System.out.println("[INFO] " + message);
    }

    public static void error(String message) {
        Allure.addAttachment("Ошибка", "text/plain", message);
        System.err.println("[ERROR] " + message);
    }

    public static void debug(String message) {
        Allure.addAttachment("Отладка", "text/plain", message);
        System.out.println("[DEBUG] " + message);
    }

    public static void warn(String message) {
        Allure.addAttachment("Предупреждение", "text/plain", message);
        System.out.println("[WARN] " + message);
    }
}