package ru.netology.service;

import org.junit.Assert;
import org.junit.Test;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturn100WhenAmountIs900() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        Assert.assertEquals(100, actual);
    }

    @Test
    public void shouldReturn0WhenAmountIs1000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1000);
        Assert.assertEquals(0, actual);
    }

    @Test
    public void shouldReturn900WhenAmountIs1100() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1100);
        Assert.assertEquals(900, actual);
    }

    @Test
    public void shouldReturn0WhenAmountIs2000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(2000);
        Assert.assertEquals(0, actual);
    }
}
