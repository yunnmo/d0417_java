package com.nuist.test3;

import java.util.Scanner;

public class TestException {
    public static void main(String[] args) {
        //假设，发现名字中包含欢，则代表发现渣男，抛出异常
        Scanner sc = new Scanner(System.in);
        String jerkName = sc.nextLine();
        if (jerkName.contains("欢")||jerkName.equals("周子禾")){
            try {
                throw new JerkException("发现渣男，he~tui!");
            } catch (JerkException e) {
                e.printStackTrace();
                System.out.println("快揍他！");
            }
        }
        System.out.println("渣男测试结束");
    }
}
