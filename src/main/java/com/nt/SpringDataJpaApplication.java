package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.one.Player;
import com.nt.two.PlayerRepository;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(SpringDataJpaApplication.class, args);
		PlayerRepository bean = run.getBean(PlayerRepository.class);
		Player p=new Player();
		p.setId(101);
		p.setName("charan");
		p.setScore(45);
		p.setAge(27);
		bean.save(p);
		
		
	}

}
