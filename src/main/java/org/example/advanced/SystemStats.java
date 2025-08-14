package org.example.advanced;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;

// 2. 구현체
public class SystemStats implements SystemStatsMBean {

    private final MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();

    @Override
    public long getHeapMemoryUsed() {
        MemoryUsage usage = memoryMXBean.getHeapMemoryUsage();
        return usage.getUsed();
    }

    @Override
    public long getNonHeapMemoryUsed() {
        MemoryUsage usage = memoryMXBean.getNonHeapMemoryUsage();
        return usage.getUsed();
    }
}
