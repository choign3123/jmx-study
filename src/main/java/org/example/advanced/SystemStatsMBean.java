package org.example.advanced;

// 1. MBean 인터페이스
public interface SystemStatsMBean {

    long getHeapMemoryUsed();
    long getNonHeapMemoryUsed();
}
