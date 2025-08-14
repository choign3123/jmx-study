package org.example.advanced;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;

// 3. MBean 등록 + 원격 접속 허용
public class JmxAdvancedMain {

    public static void main(String[] args) throws Exception{
        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();

        // MBean 등록
        ObjectName statsName = new ObjectName("my.jmx.stats:type=MySystemStats");
        mbs.registerMBean(new SystemStats(), statsName);

        System.out.println("JMX HTML Adaptor started ...");
        Thread.sleep(Long.MAX_VALUE);
    }
}
