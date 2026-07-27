package ru.netology.service;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturn100WhenAmountIs900() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(900);

        Assert.assertEquals(actual, 100);
    }

    @Test
    public void shouldReturn0WhenAmountIs1000() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1000);

        Assert.assertEquals(actual, 0);
    }

    @Test
    public void shouldReturn0WhenAmountIs2000() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(2000);

        Assert.assertEquals(actual, 0);
    }

    @Test
    public void shouldReturn900WhenAmountIs1100() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1100);

        Assert.assertEquals(actual, 900);
    }
}



