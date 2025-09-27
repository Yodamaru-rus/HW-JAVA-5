package ru.netology.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


public class VacationServiceTest {

    @Test
    public void example1() {
        VacationService service = new VacationService();

        // подготавливаем данные:
        int expected = 3;

        int income = 10_000;
        int expenses = 3_000;
        int threshold = 20_000;

        // вызываем целевой метод:
        int actual = service.calcVacation(income, expenses, threshold);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void example2() {
        VacationService service = new VacationService();

        // подготавливаем данные:
        int expected = 2;

        int income = 100_000;
        int expenses = 60_000;
        int threshold = 150_000;

        // вызываем целевой метод:
        int actual = service.calcVacation(income, expenses, threshold);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }
}
