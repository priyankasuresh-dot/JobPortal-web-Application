package service;

import org.springframework.stereotype.Service;
import dao.UserDAO;
import model.User;

@Service
public class UserService {

    UserDAO dao = new UserDAO();

    public boolean register(User user) {
        return dao.register(user);
    }

    public User login(String email, String password) {
        return dao.login(email, password);
    }
}