package ru.synergy.academy.orderrefactor;

//Сервис для управления запасами на складе.

public class InventoryService {

    public void updateInventory(Order order) {
        System.out.println("📦 Обновлены запасы для заказа #" + order.getId());
    }
}
