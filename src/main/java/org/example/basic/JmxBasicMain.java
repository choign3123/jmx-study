package org.example.basic;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;

// 3. MBeanServer에 등록
public class JmxBasicMain {

    /**
     * [JMX 원격 접근이 가능하도록 JVM 옵션 추가]
     *
     * -Dcom.sun.management.jmxremote \
     * -Dcom.sun.management.jmxremote.port=9999 \
     * -Dcom.sun.management.jmxremote.authenticate=false \
     * -Dcom.sun.management.jmxremote.ssl=false \
     */

    public static void main(String[] args) throws Exception {
        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();

        ObjectName name = new ObjectName("my.jmx.study:type=MyHello");
        Hello mbean = new Hello();
        mbs.registerMBean(mbean, name);

        System.out.println("JMX MBean registered. Keep the program running...");
        Thread.sleep(Long.MAX_VALUE);
    }
}
