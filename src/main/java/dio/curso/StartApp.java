package dio.curso;

import dio.curso.model.User;
import dio.curso.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StartApp implements CommandLineRunner {
        @Autowired
        private UserRepository repository;

    @Override
    public void run(String... args) throws Exception {
        List<User> users = repository.filtrarPorNome("DANIEL");
        for (User u: users) {
            System.out.println(u);
        }
        User user = new User();
        user.setName("DANIEL");
        user.setUsername("Victor");
        user.setPassword("dio 123");
        repository.save(user);

        User user2 = new User();
        user2.setName("DANIEL");
        user2.setUsername("Ferreira");
        user2.setPassword("dio 123");
        repository.save(user2);

        User user3 = new User();
        user3.setName("DANIEL");
        user3.setUsername("Victor");
        user3.setPassword("quatro");
        repository.save(user3);


        for (User u: repository.findAll()) {
            System.out.println(u);
        }

    }
}
