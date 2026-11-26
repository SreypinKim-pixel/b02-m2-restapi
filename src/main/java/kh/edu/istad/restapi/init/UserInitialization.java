package kh.edu.istad.restapi.init;


import jakarta.annotation.PostConstruct;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserInitialization {
    private final UserRepository userRepository;

    @PostConstruct
    void init() {
        if (userRepository.existsByUsername("Admin")) {
            return;
        }

        log.info("Initializing user data...");
        User user1 = new User();
        user1.setUsername("Admin");
        user1.setPassword("qwer");
        user1.setIsActive(true);
        User user2 = new User();
        user2.setUsername("Jonh");
        user2.setPassword("qwer282");
        user2.setIsActive(true);
        User user3 = new User();
        user3.setUsername("Editor");
        user3.setPassword("ajhahja");
        user3.setIsActive(true);
        //2. Start saving user into database table
       if (userRepository.count()== 0) {
           userRepository.save(user1);
           userRepository.save(user2);
           userRepository.save(user3);
       }

    }
}
