package com.nuist.test4;

import java.util.Random;
import java.util.Scanner;

public class Test {
//    常用类
    // 系统输入类
//    数学计算类
//    随机数类
//    时间相关类
    //封装类
    //对应8个基本数据类型
    // Byte Short Inter Long Float Double Boolean Character
//    字符串相关类型String StringBuild
public static void main(String[] args) {
//    System.out.println(Math.ceil(-1.1));
//    System.out.println(Math.ceil(-1.9));
//    System.out.println(Math.pow(2,3));
//    System.out.println(Math.round(1.2));
//    System.out.println(Math.round(1.9));
//    System.out.println(Math.sqrt(9));
//    System.out.println(Math.abs(-9));
//    System.out.println(Math.random());
//    Random r = new Random();
//    System.out.println(r.nextInt(100));
//    System.out.println(r.nextInt(11)+20);
    Scanner sc = new Scanner(System.in);
    String a= sc.nextLine();
    System.out.println("==========");
    int b=sc.nextInt();
    float c=sc.nextFloat();
    //使用Scanner的时候，全部使用nextLine获取
    //再借助封装类完成类型转换
    int d=Integer.parseInt(sc.nextLine());

}
}
