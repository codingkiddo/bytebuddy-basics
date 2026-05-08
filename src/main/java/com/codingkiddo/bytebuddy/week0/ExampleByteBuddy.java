package com.codingkiddo.bytebuddy.week0;

import net.bytebuddy.ByteBuddy;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;

public class ExampleByteBuddy {

    public static void main(String[] args) throws Exception {
        Class<?> dynamicType = new ByteBuddy()
                .subclass(Object.class)
                .name("com.codingkiddo.generated.DynamicObject")
                .make()
                .load(ExampleByteBuddy.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER)
                .getLoaded();

        Object instance = dynamicType.getDeclaredConstructor().newInstance();

        System.out.println("Generated class: " + dynamicType.getName());
        System.out.println("Instance type: " + instance.getClass().getName());
    }
}