package org.example.practice;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;

public class CounterMain {

    public static void main(String[] args) throws Exception {
        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
        ObjectName name = new ObjectName("my.jmx.counter:type=MyCounter");

        Counter mbean = new Counter();
        mbs.registerMBean(mbean, name);

        System.out.println("Start Counter ...");
        Thread.sleep(Long.MAX_VALUE);
    }
}
