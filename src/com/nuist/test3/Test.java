package com.nuist.test3;


public class Test {
    public static void main(String[] args) {
//        String name="zzh";
//        if (name.equals("zzh")){
//            // 可以通过人为的设定
//            throw new RuntimeException("发现zzh，警报");
//
//               throw new Exception("发现zzh，警报！");
//
//        }
        //throws 方法声明处编写，表示方法产生异常的一种可能
        //方法的调用要么使用try catch进行处理
        //要么使用throws向上抛出，将异常传递给上层调用者处理

        //throw和throws的区别
        //1.使用位置不一样，throw出现在方法中
//        throws出现在方法声明处
        //2。throw会明确抛出一个异常对象
//        throws表示方法有产生异常的可能，但不一定会有异常
        //3.两者都是消极的异常处理方案，最终还是通过try catch来处理异常


        syp();

    }
    public static void syp(){
        zzh();
    }
    public static void zzh(){
        try {
            tyh();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static void tyh() throws Exception{

    }
}
