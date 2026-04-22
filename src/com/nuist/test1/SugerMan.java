package com.nuist.test1;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
//在编译的时候给类自动生成所有的setter getter toString equals hashcode等方法
@Data
//生成无参构造方法
@NoArgsConstructor
//生成有参构造方法
@AllArgsConstructor
//对没有成员变量的类来说
// AllArgsConstructor 所生成的构造方法是无参构造方法

//构建器注解 支持链式调用
@Builder
public class SugerMan {
    private String name;
    private int age;
    private String gender;
}
