# Spring Core Fundamentals – Task 01

## Project Overview

This project demonstrates fundamental Spring Core concepts using Java 21, Maven, and Spring Framework 6.2.3.

## 1. Dependency Injection

Implemented:
- `NotificationService` interface.
- `EmailNotificationService` and `SmsNotificationService`.
- `UserService` using constructor injection for the notification service.
- Setter injection for username and age.

## 2. XML Configuration

Configured beans using `applicationContext.xml`.

Expected output:

```text
Email Notification: Welcome Ahmed, your age is 25
```

## 3. Annotation-Based Configuration

Used:
- `@Configuration`
- `@ComponentScan`
- `@Service`
- `@Autowired`
- `@Qualifier`
- `@Value`
- `@PropertySource`

Expected output:

```text
SMS Notification: Welcome Ahmed, your age is 25
```

## 4. Bean Scope Comparison

| Scope | user1 == user2 | init() calls | destroy() calls |
|---|---|---:|---:|
| Singleton | true | 1 | 1 |
| Prototype | false | 3 | 0 |

### Explanation

- Singleton: Spring creates one instance per bean definition per container and returns the same instance every time.
- Prototype: Spring creates a new instance every time the bean is requested.
- Spring automatically invokes the destruction callback for singleton beans when the container closes.
- Spring does not automatically invoke destruction callbacks for prototype beans.

## 5. Bean Lifecycle

Implemented lifecycle callbacks using:

- `@PostConstruct`: Executes after dependency injection.
- `@PreDestroy`: Executes before a managed singleton bean is destroyed.

## 6. Singleton Design Pattern

Implemented a Java Singleton class called `Logger`.

The class has:
- A private constructor.
- A private static final instance.
- A public static `getInstance()` method.

Test:

```java
Logger logger1 = Logger.getInstance();
Logger logger2 = Logger.getInstance();

System.out.println(logger1 == logger2);
```

Output:

```text
true
```

Both references point to the same Logger instance.
