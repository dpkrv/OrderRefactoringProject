package ru.synergy.academy.orderrefactor;

import java.util.List;
import ru.synergy.academy.orderrefactor.Order;

/*
Класс для обработки заказов.
Применены принципы SOLID:
SRP: каждый сервис отвечает за свою задачу
DIP: зависимости внедряются через конструктор
*/

public class OrderProcessor {
    private final List<Order> orders;
    private final EmailService emailService;
    private final InventoryService inventoryService;
    private final InvoiceService invoiceService;
    private final ShippingService shippingService;

    public OrderProcessor(List<Order> orders,
                          EmailService emailService,
                          InventoryService inventoryService,
                          InvoiceService invoiceService,
                          ShippingService shippingService) {
        this.orders = orders;
        this.emailService = emailService;
        this.inventoryService = inventoryService;
        this.invoiceService = invoiceService;
        this.shippingService = shippingService;
    }


    //Метод обработки заказов.

    public void processOrders() {
        for (Order order : orders) {
            switch (order.getStatus()) {
                case "confirmed" -> processConfirmedOrder(order);
                case "shipped" -> shippingService.updateShippingStatus(order);
                default -> System.out.println("⚠ Неизвестный статус: " + order.getStatus());
            }
        }
    }

    private void processConfirmedOrder(Order order) {
        emailService.sendConfirmationEmail(order);
        inventoryService.updateInventory(order);
        invoiceService.generateInvoice(order);
    }
}
