package com.nuist.test1;

public class Student {
    private int id;
    private String name;
    private int age;
    public Student(){}

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + "'" +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj){
            return true;
        }
        if (obj==null||!(obj instanceof Student)){
            return false;
        }
        //对参数进行向下转型
        Student s = (Student) obj;
        //对学生对象的所有属性进行依次判断
        return this.id == s.id && this.name.equals(s.name)&&this.age==s.age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
