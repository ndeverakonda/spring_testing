## 1. How can we configure the application context when running tests with `@SpringBootTest`?

The application context can be configured by specifying configuration classes, importing additional configurations, activating profiles, or overriding properties.

**Example using configuration classes:**

```java
@SpringBootTest(classes = {TestBean.class, AppConfig.class})
```

**Example using `@Import`:**

```java
@Import(TestConfig.class)
```

**Example using profiles:**

```java
@ActiveProfiles("test")
```

**Example overriding properties:**

```java
@SpringBootTest(properties = "server.port=9090")
```

---

## 2. How can you exclude auto configuration from a test?

Auto-configuration can be excluded using annotations or properties.

**Example using `@SpringBootTest`:**

```java
@SpringBootTest(exclude = DataSourceAutoConfiguration.class)
```

**Example using `@EnableAutoConfiguration`:**

```java
@EnableAutoConfiguration(exclude = DataSourceAutoConfiguration.class)
```

**Example using properties:**

```properties
spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
```

---

## 3. How many application contexts can be cached when running tests? What are the side effects?

By default, Spring caches up to **32 application contexts** and uses a least recently used (LRU) policy to evict old ones.

If the cache size is increased, fewer contexts need to be recreated, which can improve performance, but it increases memory usage.

If there is no caching, a new application context is created for every test, which significantly slows down test execution and increases CPU and resource usage.

---

## 4. Can `@MockBean` be used if the bean is not already defined in the application context?

Yes, `@MockBean` can be used even if the bean does not exist.

Spring will create a mock bean and register it in the application context.

**Example:**

```java
@MockBean
private SomeService someService;
```

In this case, even if `SomeService` is not defined anywhere, Spring creates a mock and injects it where required.
