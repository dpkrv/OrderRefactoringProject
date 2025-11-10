package ru.synergy.academy.orderrefactor;

//Сервис для отправки электронных писем.

public class EmailService {

    public void sendConfirmationEmail(Order order) {
        System.out.println("📧 Отправлено письмо-подтверждение по заказу #" + order.getId());
    }
}

