package services;

import dao.UserDao;
import models.Auto;
import models.User;

import java.util.List;

public class UserService {

    private final UserDao usersDao = new UserDao();

    public UserService() {};

    public User findUser(long id) {
        return usersDao.findById(id);
    }

    public void saveUser(User user) {
        usersDao.save(user);
    }

    public void deleteUser(User user) {
        usersDao.delete(user);
    }

    public void updateUser(User user) {
        usersDao.update(user);
    }

    public List<User> findAllUsers() {
        return usersDao.findAll();
    }

    public Auto autoById(long id) {
        return usersDao.findAutoById(id);
    }

    public List<Auto> findAllAutos() {
        return usersDao.allAutos();
    }

    public void saveAuto(Auto auto) {
        usersDao.saveAuto(auto);
    }
}
