package ru.synergy.academy.orderrefactor;

import java.util.Arrays;
import java.util.List;

/*
Главный класс приложения.
Тестирует работу после рефакторинга.
*/
public class Main {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(1, "confirmed"),
                new Order(2, "shipped"),
                new Order(3, "confirmed")
        );

        OrderProcessor processor = new OrderProcessor(
                orders,
                new EmailService(),
                new InventoryService(),
                new InvoiceService(),
                new ShippingService()
        );

        processor.processOrders();
    }
}
