package org.example.basic;

// 1. MBean 인터페이스 정의
public interface HelloMBean {
    String getMessage();
    void setMessage(String message);
    void sayHello();
}
