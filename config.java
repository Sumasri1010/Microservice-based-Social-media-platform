// ConfigServerApplication.java
@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConfigServerApplication.class, args);
    }
}


// EurekaServerApplication.java
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}


// ApiGatewayApplication.java
@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}

// UserServiceApplication.java
@SpringBootApplication
@EnableDiscoveryClient
@RestController
@RequestMapping("/users")
public class UserServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

    @GetMapping
    public String users() { return "User Service"; }
}

// PostServiceApplication.java
@SpringBootApplication
@EnableDiscoveryClient
@RestController
@RequestMapping("/posts")
public class PostServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(PostServiceApplication.class, args);
    }

    @GetMapping
    public String posts() { return "Post Service"; }
}

// NotificationServiceApplication.java
@SpringBootApplication
@EnableDiscoveryClient
@EnableRabbit
@RestController
public class NotificationServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
    }
}

// ChatServiceApplication.java
@SpringBootApplication
@EnableDiscoveryClient
@RestController
@RequestMapping("/chat")
public class ChatServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChatServiceApplication.class, args);
    }

    @GetMapping
    public String chat() { return "Chat Service"; }
}

// MediaServiceApplication.java
@SpringBootApplication
@EnableDiscoveryClient
@RestController
@RequestMapping("/media")
public class MediaServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MediaServiceApplication.class, args);
    }

    @GetMapping
    public String media() { return "Media Service"; }
}