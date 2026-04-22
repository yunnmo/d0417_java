package com.nuist.test5;

public class KasaburyMobile {
    private boolean isPhoneOn;
    private int batteryLife;
    private boolean isConnectedNetwork;
    private int signalStrength;

    private static final int MAX_CONTACT = 11;
    private String[] ownerKasaburyContact;
    private int contactCount;
    private KasaburyContacts[] kasaburyContacts;

    public KasaburyMobile() {
        System.out.println("KasaburyMobile的无参构造方法");
    }

    public KasaburyMobile(boolean isPhoneOn, int betteryLife, boolean isConnectedNetwork, int signalStrength) {
        this.isPhoneOn = false;
        this.batteryLife = 25;
        this.isConnectedNetwork = false;
        this.signalStrength = 0;
        this.ownerKasaburyContact =
        this.kasaburyContacts = new KasaburyContacts[MAX_CONTACT];
        this.contactCount=0;
    }

    public boolean isPhoneOn() {
        return isPhoneOn;
    }

    public int getBatteryLife() {
        return batteryLife;
    }

    public void changeBattery(int newBattery) {
        if (newBattery < 0 || newBattery > 100) {
            System.out.println("更换好的电池");
        } else {
            batteryLife = newBattery;
        }
    }

    public void chargePhone() {
        if (batteryLife >= 100) {
            System.out.println("电已充满");
        }
        while (batteryLife < 100) {
            batteryLife += 1;
        }
    }

    public void usePhone(int k) {
        int powerConsumption;
        if (batteryLife == 0) {
            isPhoneOn = false;
        } else {
            powerConsumption = batteryLife - k;
            System.out.println("使用手机消耗电量为：" + powerConsumption);
        }
    }

    public void setPhoneOn() {
            if (isPhoneOn){
                isPhoneOn=true;
            }
    }

    public boolean isConnectedNetwork() {
        return isConnectedNetwork;
    }

    public void connectNetwork() {
        isConnectedNetwork=true;
    }

    public void disconnectNetwork() {
        isConnectedNetwork = false;
    }

    public int getSignalStrength() {
        return signalStrength;
    }

    public void setSignalStrength(int n) {
        if (n < 0 || n > 5){
            System.out.println("设置错误");
        } else if (n==0) {
            disconnectNetwork();
        }else {
            connectNetwork();
        }
    }
    public void addContact(KasaburyContact contact){

    }
    public void removeContact(KasaburyContact contact){

    }
    public String searchContact(String name){

    }
    public void getCopyOfOwnerContact(){

    }
    public int getNumberOfContacts(){
        return contactCount;
    }
    public String  addChatMessage(String message1,String message2,String message3){
    }
    public String getLastMessage(String message){
        return

    }public String getOldestMessage(String message){

    }public String clearChatHistory(String message){

    }

}


