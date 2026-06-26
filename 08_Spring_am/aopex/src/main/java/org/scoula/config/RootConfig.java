package org.scoula.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
// 1. AOP 기능 활성화
@EnableAspectJAutoProxy
// 2. 컴포넌트 스캔 경로 지정 (두 군데 다 스캔하도록 배열로 지정)
@ComponentScan(basePackages = {
        "org.scoula.advice",
        "org.scoula.sample.service"
})
public class RootConfig {



}
