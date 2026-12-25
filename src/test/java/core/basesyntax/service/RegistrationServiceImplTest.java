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

    private static final int VALID_AGE = 19;
    private static final int MIN_AGE = 18;
    private static final int UNDERAGE = 17;
    private static final String VALID_LOGIN = "Jackson";
    private static final String VALID_PASSWORD = "Password";
    private static final int NEGATIVE_AGE = -1;
    private static final String LOGIN_LENGTH_THREE = "Max";
    private static final String LOGIN_LENGTH_FIVE = "David";
    private static final String MIN_LENGTH_LOGIN = "Bogdan";
    private static final String LONG_LOGIN = "Maximus";
    private static final String PASSWORD_LENGTH_THREE = "123";
    private static final String PASSWORD_LENGTH_FIVE = "12345";
    private static final String MIN_LENGTH_PASSWORD = "123456";
    private static final String LONG_PASSWORD = "12345678";
    private static final String EMPTY_STRING = "";

    private User user;
    private StorageDao storage;
    private RegistrationService registrationService;

    @BeforeEach
    void setUp() {
        Storage.people.clear();
        user = new User();
        user.setAge(VALID_AGE);
        user.setLogin(VALID_LOGIN);
        user.setPassword(VALID_PASSWORD);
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
        user.setAge(UNDERAGE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject underage user");
    }

    @Test
    void register_loginLengthThree_notOk() {
        user.setLogin(LOGIN_LENGTH_THREE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject a user with a short login");
    }

    @Test
    void register_loginLengthFive_notOk() {
        user.setLogin(LOGIN_LENGTH_FIVE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject a user with a short login");
    }

    @Test
    void register_passwordLengthThree_notOk() {
        user.setPassword(PASSWORD_LENGTH_THREE);
        assertThrows(RegistrationException.class,
                () -> registrationService.register(user),
                "Should reject a user with a short password");
    }

    @Test
    void register_passwordLengthFive_notOk() {
        user.setPassword(PASSWORD_LENGTH_FIVE);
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
        user.setPassword(EMPTY_STRING);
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
        user.setLogin(EMPTY_STRING);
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
        user.setAge(NEGATIVE_AGE);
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
        user.setAge(MIN_AGE);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_aboveMinAge_ok() {
        user.setAge(VALID_AGE);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_minLoginLength_ok() {
        user.setLogin(MIN_LENGTH_LOGIN);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_longLogin_ok() {
        user.setLogin(LONG_LOGIN);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_minPasswordLength_ok() {
        user.setPassword(MIN_LENGTH_PASSWORD);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_longPassword_ok() {
        user.setPassword(LONG_PASSWORD);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }

    @Test
    void register_uniqueLogin_ok() {
        user.setLogin(MIN_LENGTH_LOGIN);
        User existUser = new User();
        existUser.setLogin(VALID_LOGIN);
        storage.add(existUser);

        User actual = registrationService.register(user);

        assertEquals(user, actual);
        assertEquals(user, storage.get(user.getLogin()));
    }
}
