package org.example.client;

import javax.management.Attribute;
import javax.management.MBeanServerConnection;
import javax.management.ObjectName;
import javax.management.remote.JMXConnector;
import javax.management.remote.JMXConnectorFactory;
import javax.management.remote.JMXServiceURL;

public class CounterClient {

    public static void main(String[] args) throws Exception {
        // 1. JMX 서버 URL 생성
        String url = "service:jmx:rmi:///jndi/rmi://localhost:8888/jmxrmi";
        JMXServiceURL jmxServiceURL = new JMXServiceURL(url);

        // 2. JMX 서버에 연결
        try (JMXConnector jmxc = JMXConnectorFactory.connect(jmxServiceURL, null)) {
            MBeanServerConnection mbsc = jmxc.getMBeanServerConnection();

            // 3. ObjectName 지정 (서버쪽에서 등록한 이름과 동일해야됨)
            ObjectName mbeanName = new ObjectName("my.jmx.counter:type=MyCounter");

            // 6. 메소드 호출
            System.out.println("메소드 호출!");
            mbsc.invoke(mbeanName, "increment", null, null);
            mbsc.invoke(mbeanName, "increment", null, null);
            mbsc.invoke(mbeanName, "printCount", null, null);
        }
    }
}
