package ru.netology.javaqadiplom;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class SavingAccountTest {

    // Тесты конструктора

    @Test
    public void shouldCreateAccountWithValidParams() {
        SavingAccount account = new SavingAccount(2_000, 1_000, 10_000, 5);

        assertEquals(2_000, account.getBalance());
        assertEquals(1_000, account.getMinBalance());
        assertEquals(10_000, account.getMaxBalance());
        assertEquals(5, account.getRate());
    }

    @Test
    public void shouldThrowExceptionIfRateIsNegative() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(2_000, 1_000, 10_000, -5);
        });
    }

    @Test
    public void shouldThrowExceptionIfMinBalanceIsNegative() {
        SavingAccount account = new SavingAccount(2_000, -1_000, 10_000, 5);

        assertEquals(2_000, account.getBalance());
        assertEquals(-1_000, account.getMinBalance());
        assertEquals(10_000, account.getMaxBalance());
        assertEquals(5, account.getRate());
    }

    // Тест проходит, если выброшено исключение
    @Test
    public void shouldThrowExceptionIfMinBalanceOrMaxBalanceOrInitialBalanceIsNegative() {
        int initialBalance = 2_000;
        int minBalance = -1_000;
        int maxBalance = 10_000;
        int rate = 5;

        try {
            new SavingAccount(initialBalance, minBalance, maxBalance, rate);
            fail("Исключение не было выброшено");
        } catch (IllegalArgumentException e) {
            String expected = "Начальный баланс, минимальный баланс и максимальный баланс не могут быть отрицательными."
                    + "\nВы ввели:"
                    + "\nНачальный баланс: " + initialBalance
                    + "\nМинимальный баланс: " + minBalance
                    + "\nМаксимальный баланс: " + maxBalance;

            assertEquals(expected, e.getMessage());
        }
    }


    // Тест проходит в случае ошибки. Тест падает, если все правильно и выпадает эксепшн.
    @Test
    public void shouldCreateAccountIfMinBalanceMoreThanMaxBalance() {
        SavingAccount account = new SavingAccount(2_000, 10_000, 1_000, 5);

        assertEquals(2_000, account.getBalance());
        assertEquals(10_000, account.getMinBalance());
        assertEquals(1_000, account.getMaxBalance());
        assertEquals(5, account.getRate());
    }

    // Тест проходит в случае эксепшена (так и должно быть)
    @Test
    void shouldThrowExceptionIfMinBalanceIsGreaterThanMaxBalance() {
        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new SavingAccount(2_000, 10_000, 1_000, 5)
        );
        assertEquals("Минимальный баланс не может быть больше максимального", e.getMessage());
    }

    // Тест проходит, если есть ошибка.
    @Test
    public void shouldThrowExceptionIfInitialBalanceLessThanMinBalance() {
        SavingAccount account = new SavingAccount(500, 1_000, 10_000, 5);

        assertEquals(500, account.getBalance());
        assertEquals(1_000, account.getMinBalance());
        assertEquals(10_000, account.getMaxBalance());
        assertEquals(5, account.getRate());
    }

    // Тест проходит в случае эксепшена
    @Test
    public void shouldThrowExceptionIfInitialBalanceLessThanMinOrMoreThanMaxBalance() {
        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new SavingAccount(500, 1_000, 10_000, 5)
        );
        assertEquals("Начальный баланс не может быть больше максимального или меньше минимального баланса.", e.getMessage());

    }

    // Тест проходит, если ошибка. Тест падает, если срабатывает эксепшн - так и должно быть.
    @Test
    public void shouldThrowExceptionIfInitialBalanceMoreThanMaxBalance() {
        SavingAccount account = new SavingAccount(15_000, 1_000, 10_000, 5);

        assertEquals(15_000, account.getBalance());
        assertEquals(1_000, account.getMinBalance());
        assertEquals(10_000, account.getMaxBalance());
        assertEquals(5, account.getRate());
    }

    // Тесты пополнения (add)

    @Test
    public void shouldAddLessThanMaxBalance() {
        SavingAccount account = new SavingAccount(2_000, 1_000, 10_000, 5);

        boolean result = account.add(3_000);

        Assertions.assertTrue(result);
        assertEquals(2_000 + 3_000, account.getBalance());
    }

    @Test
    public void shouldAddUpToMaxBalance() {
        SavingAccount account = new SavingAccount(2_000, 1_000, 10_000, 5);

        boolean result = account.add(8_000);

        Assertions.assertTrue(result);
        assertEquals(10_000, account.getBalance());
    }

    @Test
    public void shouldNotAddMoreThanMaxBalance() {
        SavingAccount account = new SavingAccount(2_000, 1_000, 10_000, 5);

        boolean result = account.add(9_000);

        Assertions.assertFalse(result);
        assertEquals(2_000, account.getBalance());
    }

    @Test
    public void shouldNotAddNegativeOrZeroAmount() {
        SavingAccount account = new SavingAccount(2_000, 1_000, 10_000, 5);

        Assertions.assertFalse(account.add(-500));
        Assertions.assertFalse(account.add(0));
        assertEquals(2_000, account.getBalance());
    }

    // Тесты оплаты (pay)

    @Test
    public void shouldPayWithinLimit() {
        SavingAccount account = new SavingAccount(5_000, 1_000, 10_000, 5);

        boolean result = account.pay(2_000);

        Assertions.assertTrue(result);
        assertEquals(3_000, account.getBalance());
    }

    @Test
    public void shouldPayDownToMinBalance() {
        SavingAccount account = new SavingAccount(5_000, 1_000, 10_000, 5);

        boolean result = account.pay(4_000);

        Assertions.assertTrue(result);
        assertEquals(1_000, account.getBalance());
    }

    @Test
    public void shouldNotPayBelowMinBalance() {
        SavingAccount account = new SavingAccount(5_000, 1_000, 10_000, 5);

        boolean result = account.pay(4_500);

        Assertions.assertFalse(result);
        assertEquals(5_000, account.getBalance());
    }

    @Test
    public void shouldNotPayNegativeOrZeroAmount() {
        SavingAccount account = new SavingAccount(5_000, 1_000, 10_000, 5);

        Assertions.assertFalse(account.pay(-500));
        Assertions.assertFalse(account.pay(0));
        assertEquals(5_000, account.getBalance());
    }

    // Тесты расчёта процентов (yearChange)

    @Test
    public void shouldCalculateYearChange() {
        SavingAccount account = new SavingAccount(200, 0, 10_000, 15);

        assertEquals(30, account.yearChange());
    }

    @Test
    public void shouldCalculateYearChangeForBalanceLessThan100() {
        SavingAccount account = new SavingAccount(99, 0, 10_000, 10);

        assertEquals(9, account.yearChange());
    }
}
