package com.nuist.test1;

public class Test {
    public static void main(String[] args) {
//        Object o = new Object();
//        Student s=new Student();
//        s.setId(1);
//        s.setName("张三");
//        s.setAge(18);
//        Student s2=new Student();
//        s2.setId(1);
//        s2.setName("张三");
//        s2.setAge(16);
//        System.out.println(s.equals(s2));
//        SugerMan s1=new SugerMan();
//        s1.setName("syp");
//        s1.setGender("男");
//        s1.setAge(18);
//        System.out.println(s1);
//        SugerMan s2=new SugerMan("syp",18,"男");
//        System.out.println(s1.equals(s2));
        SugerMan sm =SugerMan.builder()
                .name("zzh")
                .gender("男")
                .build();
        System.out.println(sm);

    }
}
