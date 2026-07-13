package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

import java.util.ArrayList;

public class UserRepositoryImpl  implements  UserRepository{

    private ArrayList<User>users= new ArrayList<>();
    private int count= 0;



    @Override
    public User save(User user) {
        users.add(user);
        user.setId(++count);
        return user;


    }


    @Override
    public long count() {
        return users.size();
    }

    @Override
    public User findById(int id) {
        for (User user : users){
            if (user.getId()==id) return user;
        }
        throw new IllegalArgumentException("invalid id");
    }

    @Override
    public boolean existsById(int id) {
        for (User user : users){
            if (user.getId()==id) return true;
        }
      return false;
    }

    @Override
    public ArrayList<User> findAll() {

        ArrayList<User>copy=new ArrayList<>(users);
        return copy;
    }

    @Override
    public void deleteById(int id) {
   User user = findById(id);
      users.remove(user);
    }

    @Override
    public void delete(User user) {
        users.remove(user);
    }

    @Override
    public void deleteAll() {
        users.clear();
    }

    @Override
    public ArrayList<User> saveAll(ArrayList<User> users) {
          for(User user:users){
              save(user);
          }
          return users;
    }


}
