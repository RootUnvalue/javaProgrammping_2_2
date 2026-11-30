package week12.ch12.sec04;

import java.util.Properties;
import java.util.Set;

public class GetPropertyExample {
    public static void main(String[] args) {
        String osName = System.getProperty("os.name");
        String userName = System.getProperty("user.name");
        String userHome = System.getProperty("user.home");

        System.out.println("OS : " + osName);
        System.out.println("User name : " + userName);
        System.out.println("User home : " + userHome);

        System.out.println("key : value");
        Properties props = System.getProperties();
        Set keys = props.keySet();
        for(Object k : keys) {
            String key = (String) k;
            String value = props.getProperty(key);
            System.out.printf("%-40s : %s\n", key, value);
        }
    }
}
