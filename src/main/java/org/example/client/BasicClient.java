package org.example.client;

import javax.management.Attribute;
import javax.management.MBeanServerConnection;
import javax.management.ObjectName;
import javax.management.remote.JMXConnector;
import javax.management.remote.JMXConnectorFactory;
import javax.management.remote.JMXServiceURL;

public class BasicClient {

    public static void main(String[] args) throws Exception {
        // 1. JMX 서버 URL 생성
        String url = "service:jmx:rmi:///jndi/rmi://localhost:9999/jmxrmi";
        JMXServiceURL jmxServiceURL = new JMXServiceURL(url);

        // 2. JMX 서버에 연결
        try (JMXConnector jmxc = JMXConnectorFactory.connect(jmxServiceURL, null)) {
            MBeanServerConnection mbsc = jmxc.getMBeanServerConnection();

            // 3. ObjectName 지정 (서버쪽에서 등록한 이름과 동일해야됨)
            ObjectName mbeanName = new ObjectName("my.jmx.study:type=MyHello");

            // 4. 속성 읽기
            String message = (String) mbsc.getAttribute(mbeanName, "Message");
            System.out.println("현재 message: " + message);

            // 5. 속셩 변경
            Attribute attribute = new Attribute("Message", "Hello from Client!");
            mbsc.setAttribute(mbeanName, attribute);
            System.out.println("Message 변경 완료");

            // 6. 메소드 호출
            mbsc.invoke(mbeanName, "sayHello", null, null);
        }
    }
}
