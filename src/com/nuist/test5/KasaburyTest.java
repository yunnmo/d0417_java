package com.nuist.test5;

public class KasaburyTest {
    public static void main(String[] args) {
        KasaburyMobile phone = new KasaburyMobile();
        phone.setPhoneOn();
        phone.connectNetwork();
        KasaburyContact contact = new KasaburyContact("张", "三", "1234567890");
        phone.addContact(contact);
        phone.addChatMessage("张","你好！","我");
        String lastMessage = phone.getLastMessage("张");
        System.out.println(lastMessage);
        phone.chargePhone();
    }
}
