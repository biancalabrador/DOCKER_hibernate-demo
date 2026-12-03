package com.spring.hibernate_demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:hibernate-demo-test",
		"spring.datasource.username=sa",
		"spring.datasource.password="
})
class HibernateDemoApplicationTests {

	@Test
	void contextLoads() {
	}

}
