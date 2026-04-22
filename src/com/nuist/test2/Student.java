package com.nuist.test2;

public class Student {
    int sno;
    String name;
    //该变量就是常量
    final static int CLASS_NO = 599;
    public static void showClassNO(){
        System.out.println("在静态方法中访问静态属性："+CLASS_NO);
    }
    public void display(){
        System.out.println("在成员方法中访问静态属性："+name);
    }
    public Student(){
        System.out.println("Student无参构造");
    }
    {
        System.out.println("Student非静态代码块");
    }
    static{
        System.out.println("Student静态代码块");
        System.out.println("在静态代码块中可以访问静态属性："+CLASS_NO);
        showClassNO();
    }
}
