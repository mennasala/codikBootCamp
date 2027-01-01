
package com.codik;

import com.codik.config.AppConfig;
import com.codik.service.UserService;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        // XML Configuration
        ApplicationContext xmlContext = new ClassPathXmlApplicationContext("applicationContext.xml");

        UserService xmlUserService = xmlContext.getBean("userService", UserService.class);

        xmlUserService.notifyUser();

        ((ClassPathXmlApplicationContext) xmlContext).close();


        // Annotation Configuration
        AnnotationConfigApplicationContext annotationContext = new AnnotationConfigApplicationContext(AppConfig.class);

        UserService annotationUserService = annotationContext.getBean(UserService.class);

        annotationUserService.notifyUser();

        UserService user1 = annotationContext.getBean(UserService.class);
        UserService user2 = annotationContext.getBean(UserService.class);

        System.out.println(user1 == user2);


        annotationContext.close();

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println(logger1 == logger2);

    }
}
