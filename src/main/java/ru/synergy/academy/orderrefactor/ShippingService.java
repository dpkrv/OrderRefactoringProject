package ru.synergy.academy.orderrefactor;

//Сервис для обработки доставки.

public class ShippingService {

    public void updateShippingStatus(Order order) {
        System.out.println("🚚 Статус доставки обновлен для заказа #" + order.getId());
    }
}
