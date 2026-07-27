package ru.netology.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CashbackHackServiceTest {

    @Test
    void shouldReturn100WhenAmountIs900() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        Assertions.assertEquals(100, actual);
    }

    @Test
    void shouldReturn0WhenAmountIs1000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1000);
        Assertions.assertEquals(0, actual);
    }

    @Test
    void shouldReturn900WhenAmountIs1100() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1100);
        Assertions.assertEquals(900, actual);
    }

    @Test
    void shouldReturn0WhenAmountIs2000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(2000);
        Assertions.assertEquals(0, actual);
    }
}

