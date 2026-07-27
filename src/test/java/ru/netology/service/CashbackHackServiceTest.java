package ru.netology.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CashbackHackServiceTest {

    @Test
    void shouldReturn0WhenAmountIs1000() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1000);

        Assertions.assertEquals(0, actual);
    }
}

