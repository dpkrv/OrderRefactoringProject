package ru.synergy.academy.orderrefactor;

//Сервис для генерации счетов.

public class InvoiceService {

    public void generateInvoice(Order order) {
        System.out.println("🧾 Счет сгенерирован для заказа #" + order.getId());
    }
}