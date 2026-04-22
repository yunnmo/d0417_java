package com.nuist.test2;

public interface USB {
    //接口中的所有变量默认为常量，不需要写public static final进行修饰
    String VERSION="USB3.2";
    //接口中定义的方法，除默认方法和static方法之外
    void connectUSB();
}
