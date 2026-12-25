package core.basesyntax.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.db.Storage;
import core.basesyntax.exception.RegistrationException;
import core.basesyntax.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegistrationServiceImplTest {

    private User user;
    private StorageDao storage;
    private RegistrationService registrationService;

    @BeforeEach
    void setUp() {
        Storage.people.clear();
        user = new User();
        user.setAge(19);
        user.setLogin("Jackson");
        user.setPassword("Password1");
        storage = new StorageDaoImpl();
        registrationService = new RegistrationServiceImpl();
    }

    @Test
    void register_duplicateLogin_notOk() {
        storage.add(user);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "This login already exists,");
    }

    @Test
    void register_underAge_notOk() {
        user.setAge(17);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject underage user");
    }

    @Test
    void register_loginLengthThree_notOk() {
        user.setLogin("Max");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject a user with a short login");
    }

    @Test
    void register_loginLengthFive_notOk() {
        user.setLogin("David");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject a user with a short login");
    }

    @Test
    void register_passwordLengthThree_notOk() {
        user.setPassword("123");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject a user with a short password");
    }

    @Test
    void register_passwordLengthFive_notOk() {
        user.setPassword("12345");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject a user with a short password");
    }

    @Test
    void register_nullPassword_notOk() {
        user.setPassword(null);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_emptyPassword_notOk() {
        user.setPassword("");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_nullLogin_notOk() {
        user.setLogin(null);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_emptyLogin_notOk() {
        user.setLogin("");
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_nullAge_notOk() {
        user.setAge(null);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_negativeAge_notOk() {
        user.setAge(-1);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user));
    }

    @Test
    void register_nullUser_notOk() {
        assertThrows(RegistrationException.class,
                () -> registrationService.register(null));
    }

    @Test
    void register_minAge_ok() {
        user.setAge(18);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_aboveMinAge_ok() {
        user.setAge(19);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_minLoginLength_ok() {
        user.setLogin("Bogdan");

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_longLogin_ok() {
        user.setLogin("Maximus");

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_minPasswordLength_ok() {
        user.setPassword("123456");

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_longPassword_ok() {
        user.setPassword("1234567");

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_uniqueLogin_ok() {
        user.setLogin("Bogdan");
        User existUser = new User();
        existUser.setLogin("Jackson");
        storage.add(existUser);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }
}
