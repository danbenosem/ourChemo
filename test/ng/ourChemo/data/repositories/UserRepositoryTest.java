package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class UserRepositoryTest {


    private UserRepository repository;
    private User user;


    @BeforeEach
    public void setUp() {
        repository = new UserRepositoryImpl();
        user = new User();
    }




    @Test
  public void testThatUserCanBeSaved(){

        repository.save(user);
        assertEquals(1,repository.count() );

    }

    @Test
    public void testThatSavedUserCanBeFoundById() {

      repository.save(user);
      User user2 = new User();
      repository.save(user2);
      User foundUser= repository.findById(user.getId());
      User foundSecondUser= repository.findById(user2.getId());
      assertEquals(user,foundUser);
        assertEquals(user2,foundSecondUser);

    }


    @Test

    public void testThatItWillThrowAnExceptionIfIncorrectIdIsPassed(){
       assertThrows(IllegalArgumentException.class,()->repository.findById(100));

    }


    @Test
    public void testThatUserExistsById() {

        repository.save(user);

        assertTrue(repository.existsById(user.getId()));
    }

    @Test
    public void testThatItReturnsFalse_IfTheUserDoesNot_ExistsById() {



        assertFalse(repository.existsById(user.getId()));
    }


    @Test
    public void testThatFindAllReturnsAllSavedUsers() {
        User user1 = new User();
        User user2 = new User();

        repository.save(user1);
        repository.save(user2);

        ArrayList<User> users = repository.findAll();

        assertTrue(users.contains(user1));
        assertTrue(users.contains(user2));


    }

    @Test
    public void testThatUserCanBeDeletedById() {

        repository.save(user);

        repository.deleteById(user.getId());

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatUserCanBeDeleted() {

        repository.save(user);

        repository.delete(user);

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatAllUsersCanBeDeleted() {
        repository.save(user);

        User user2 = new User();
        repository.save(user2);

        repository.deleteAll();

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatMultipleUsersCanBeSaved() {
        User user1 = new User();
        User user2 = new User();

        ArrayList<User> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);

        repository.saveAll(users);

        assertEquals(2, repository.count());
    }

}

