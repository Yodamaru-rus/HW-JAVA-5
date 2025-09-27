package ru.netology.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;


public class VacationServiceTest {

    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/vacantion.csv")
    public void example1(int expected,int income,int expenses,int threshold) {
        VacationService service = new VacationService();

        // подготавливаем данные:
//        int expected = 3;
//
//        int income = 10_000;
//        int expenses = 3_000;
//        int threshold = 20_000;

        // вызываем целевой метод:
        int actual = service.calcVacation(income, expenses, threshold);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }
//
//    @ParameterizedTest
//    public void example2() {
//        VacationService service = new VacationService();
//
//        // подготавливаем данные:
//        int expected = 2;
//
//        int income = 100_000;
//        int expenses = 60_000;
//        int threshold = 150_000;
//
//        // вызываем целевой метод:
//        int actual = service.calcVacation(income, expenses, threshold);
//
//        // производим проверку (сравниваем ожидаемый и фактический):
//        Assertions.assertEquals(expected, actual);
//    }
}
