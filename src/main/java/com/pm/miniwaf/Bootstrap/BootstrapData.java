package com.pm.miniwaf.Bootstrap;

import com.pm.miniwaf.Domain.DemoUser;
import com.pm.miniwaf.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {

    private final UserRepository userRepository;

    public BootstrapData(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public void run(String... args) throws Exception {

        DemoUser Kunal = new DemoUser();
        DemoUser Suchi = new DemoUser();
        DemoUser Raman = new DemoUser();
        DemoUser Pranav = new DemoUser();

        Kunal.setName("Kunal");
        Kunal.setUsn("1mj24cs076");
        Kunal.setAge(20);

        Suchi.setName("Suchi");
        Suchi.setUsn("1mj24cs111");
        Suchi.setAge(20);

        Raman.setName("Raman");
        Raman.setUsn("1mj24cs131");
        Raman.setAge(20);

        Pranav.setName("Pranav");
        Pranav.setUsn("1mj24cs117");
        Pranav.setAge(20);

        System.out.println("In bootstrap");

        userRepository.save(Kunal);
        userRepository.save(Suchi);
        userRepository.save(Raman);
        userRepository.save(Pranav);


    }
}
