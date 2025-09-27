package ru.netology.services;

public class VacationService {

    public int calcVacation(int income, int expense, int threshold) {
        int cash = 0;
        int spending = 0;
        int vacantion = 0;
        for (int i = 1; i < 13; i++) {
            if (cash < threshold) {
                System.out.println("Месяц " + i + ". Денег " + cash + ". Придется работать. Заработал +" + income + ", потратил -" + expense);
                cash = cash + income - expense;
            } else {
                spending = ((cash - expense) / 3) * 2;
                System.out.println("Месяц " + i + ". Денег " + cash + ". Буду отдыхать. Потратил -" + expense + ", затем ещё -" + spending);
                cash = cash - expense - spending;
                vacantion++;
            }


        }
        System.out.println("\n");
        return vacantion;
    }

}
