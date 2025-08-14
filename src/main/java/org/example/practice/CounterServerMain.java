package org.example.practice;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import javax.management.remote.JMXConnectorServer;
import javax.management.remote.JMXConnectorServerFactory;
import javax.management.remote.JMXServiceURL;
import java.lang.management.ManagementFactory;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CounterServerMain {

    public static void main(String[] args) throws Exception {
        // 1. MBeanServer 생성
        MBeanServer mbServer = ManagementFactory.getPlatformMBeanServer();

        // 2. MBean 등록
        ObjectName name = new ObjectName("my.jmx.counter:type=MyCounter");
        mbServer.registerMBean(new Counter(), name);

        // 3. RMI 레지스트리 시작 (8888 포트)
        Registry registry = LocateRegistry.createRegistry(8888);

        // 4. JMXServiceURL 생성
        JMXServiceURL url = new JMXServiceURL("service:jmx:rmi:///jndi/rmi://localhost:8888/jmxrmi");

        // 5. JMXConnectorServer 생성 및 시작
        JMXConnectorServer cs = JMXConnectorServerFactory.newJMXConnectorServer(url, null, mbServer);
        cs.start();

        System.out.println("JMXConnectorServer started at: " + url);
        Thread.sleep(Long.MAX_VALUE);
    }
}
