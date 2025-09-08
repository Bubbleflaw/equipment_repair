package com.oamic.xiaomi.springboot_demo;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
@Slf4j
@MapperScan("com.oamic.xiaomi.springboot_demo.mapper")
public class SpringbootDemoApplication {
    //声明日志记录器
    static Logger logger = LoggerFactory.getLogger(SpringbootDemoApplication.class);

/**
 * Main method to run the Spring Boot application.
 * This is the entry point of the Spring Boot application.
 *
 * @param args Command line arguments passed to the application.
 *             These arguments can be used to configure the application startup.
 */
    public static void main(String[] args) {
        SpringApplication.run(SpringbootDemoApplication.class, args);
        logger.info("启动成功");
    }

    @EventListener(ApplicationReadyEvent.class)
    public void displayAsciiArt() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║  ███╗   ██╗███████╗████████╗██████╗  █████╗ ████████╗███████╗    ███████╗██████╗ ██╗████████╗ ║");
        System.out.println("║  ████╗  ██║██╔════╝╚══██╔══╝██╔══██╗██╔══██╗╚══██╔══╝██╔════╝    ██╔════╝██╔══██╗██║╚══██╔══╝ ║");
        System.out.println("║  ██╔██╗ ██║█████╗     ██║   ██████╔╝███████║   ██║   █████╗      ███████╗██████╔╝██║   ██║    ║");
        System.out.println("║  ██║╚██╗██║██╔══╝     ██║   ██╔══██╗██╔══██║   ██║   ██╔══╝      ╚════██║██╔═══╝ ██║   ██║    ║");
        System.out.println("║  ██║ ╚████║███████╗   ██║   ██║  ██║██║  ██║   ██║   ███████╗    ███████║██║     ██║   ██║    ║");
        System.out.println("║  ╚═╝  ╚═══╝╚══════╝   ╚═╝   ╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝   ╚══════╝    ╚══════╝╚═╝     ╚═╝   ╚═╝    ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println("                              🚀 Application Started Successfully! 🚀                              ");
        System.out.println("                        💻 Happy Coding with Spring Boot & Reactor! 💻                         ");
        System.out.println();
    }
}
