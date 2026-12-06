package ru.netology.javaqadiplom;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BankTest {

    @Test
    public void shouldTransferSuccessfully() {
        Bank bank = new Bank();
        // Проверка корректного списания с одного счета и зачисления на другой
        SavingAccount from = new SavingAccount(2_000, 1_000, 10_000, 5);
        SavingAccount to = new SavingAccount(2_000, 1_000, 10_000, 5);

        boolean result = bank.transfer(from, to, 500);

        Assertions.assertTrue(result);
        Assertions.assertEquals(1_500, from.getBalance());
        Assertions.assertEquals(2_500, to.getBalance());
    }

    @Test
    public void shouldNotTransferIfAmountIsNegativeOrZero() {
        Bank bank = new Bank();
        // Проверяет защиты от некорректной суммы перевода
        SavingAccount from = new SavingAccount(2_000, 1_000, 10_000, 5);
        SavingAccount to = new SavingAccount(2_000, 1_000, 10_000, 5);

        Assertions.assertFalse(bank.transfer(from, to, 0));
        Assertions.assertFalse(bank.transfer(from, to, -500));
        Assertions.assertEquals(2_000, from.getBalance());
        Assertions.assertEquals(2_000, to.getBalance());
    }

    @Test
    public void shouldNotTransferIfFromAccountCannotPay() {
        Bank bank = new Bank();
        // Баланс 2000, минимальный остаток 1000 -> можно списать максимум 1000
        SavingAccount from = new SavingAccount(2_000, 1_000, 10_000, 5);
        SavingAccount to = new SavingAccount(2_000, 1_000, 10_000, 5);

        boolean result = bank.transfer(from, to, 1_500);

        Assertions.assertFalse(result);
        Assertions.assertEquals(2_000, from.getBalance());
        Assertions.assertEquals(2_000, to.getBalance());
    }

    @Test
    public void shouldRollbackIfToAccountCannotAdd() {
        Bank bank = new Bank();
        SavingAccount from = new SavingAccount(5_000, 1_000, 10_000, 5);
        // Баланс 9000, максимальный баланс 10000 -> можно зачислить максимум 1000
        SavingAccount to = new SavingAccount(9_000, 1_000, 10_000, 5);

        boolean result = bank.transfer(from, to, 2_000);

        Assertions.assertFalse(result);
        // Проверяем, что деньги вернулись отправителю
        Assertions.assertEquals(5_000, from.getBalance());
        Assertions.assertEquals(9_000, to.getBalance());
    }

    @Test
    public void shouldNotTransferToSameAccount() {
        Bank bank = new Bank();
        // Проверка запрета перевода денег с счёта на него же самого и неизменности баланса
        SavingAccount account = new SavingAccount(2_000, 1_000, 10_000, 5);

        boolean result = bank.transfer(account, account, 500);

        Assertions.assertFalse(result);
        Assertions.assertEquals(2_000, account.getBalance());
    }
}
