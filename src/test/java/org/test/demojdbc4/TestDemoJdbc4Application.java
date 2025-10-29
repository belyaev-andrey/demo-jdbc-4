package org.test.demojdbc4;

import org.springframework.boot.SpringApplication;

public class TestDemoJdbc4Application {

    public static void main(String[] args) {
        SpringApplication.from(DemoJdbc4Application::main).with(TestcontainersConfiguration.class).run(args);
    }

}
