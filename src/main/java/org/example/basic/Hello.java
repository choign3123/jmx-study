package org.example.basic;

// 2. MBean 구현체
public class Hello implements HelloMBean {

    private String message = "Hello, JMX!";

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public void sayHello() {
        System.out.println(message);
    }
}
