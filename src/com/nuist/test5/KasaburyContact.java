package com.nuist.test5;

public class KasaburyContact {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String[] chatHistory;
    private int messageCount;

    public KasaburyContact(){
        System.out.println("KasaburyContact的无参构造方法");
    }

    public KasaburyContact(String firstName, String lastName, String phoneNumber) {
        if (firstName == null || lastName == null) {
            System.out.println("名字和姓氏不能为空");
        }
        if (phoneNumber.length() < 6 || phoneNumber.length() > 14) {
            System.out.println("电话号码应为6-14位");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.chatHistory = new String[20];
        this.messageCount = 0;
    }

    public String getFirstName() {
        return firstName;
    }

    public void updateFirstName(String firstName) {
        if (firstName != null) {
            this.firstName = firstName;
        }
    }

    public String getLastName() {
        return lastName;
    }

    public void updateLastName(String lastName) {
        if (lastName != null) {
            this.lastName = lastName;
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void updatePhoneNumber(String phoneNumber) {
        if (phoneNumber != null && phoneNumber.length() >= 6 && phoneNumber.length() <= 14) {
            this.phoneNumber = phoneNumber;
        }
    }

    public static void copy(){

    }

    public void addChatMessage(String message) {
        if (message == null){
            System.out.println("请输入有效消息");;
        } else if (messageCount < 20) {
            chatHistory[messageCount] = message;
            messageCount++;
        }
    }

    public String getLastMessage() {
        if (messageCount == 0){
            System.out.println("没有信息");
        } else {
            return "最后一天信息为："+chatHistory[messageCount - 1];
        }
    }

    public String getOldestMessage() {
        if (messageCount == 0){
            System.out.println("没有信息");
        }else{
            return "最旧的信息为："+chatHistory[0];
        }
    }

    public String clearChatHistory() {
        if (messageCount == 0){
            System.out.println("没有信息需要清除");;
        }else{
            for (i=0;i<messageCount;i++){
                chatHistory[i]=0;
            }
            System.out.println("信息已经全部清除！");
        }
    }

    public int getMessageCount() {
        return messageCount;
    }

    public boolean checkNameMatches(String name) {
        if (name == null){
            return false;
        } else if (firstName.equals(name)||lastName.equals(name)) {
            return true;
        }
    }
}
