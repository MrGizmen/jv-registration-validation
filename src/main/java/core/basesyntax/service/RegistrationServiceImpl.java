package core.basesyntax.service;

import core.basesyntax.dao.StorageDao;
import core.basesyntax.dao.StorageDaoImpl;
import core.basesyntax.exception.RegistrationException;
import core.basesyntax.model.User;

public class RegistrationServiceImpl implements RegistrationService {
    private static final int MINIMUM_CHARACTERS = 6;
    private static final int MIN_AGE = 18;

    private final StorageDao storageDao = new StorageDaoImpl();

    @Override
    public User register(User user) {
        if (user == null) {
            throw new RegistrationException("User must not be null.");
        }
        if (user.getLogin() == null) {
            throw new RegistrationException("Login must not be null.");
        }
        if (user.getLogin().length() < MINIMUM_CHARACTERS) {
            throw new RegistrationException("Login must be at least six characters long.");
        }
        if (user.getPassword() == null) {
            throw new RegistrationException("Password must not be null.");
        }

        if (user.getPassword().length() < MINIMUM_CHARACTERS) {
            throw new RegistrationException("Password must be at least six characters long.");
        }

        if (user.getAge() == null) {
            throw new RegistrationException("Age must not be null.");
        }

        if (user.getAge() < MIN_AGE) {
            throw new RegistrationException("Not valid age: "
                    + user.getAge() + ". Min allowed age is " + MIN_AGE);
        }

        if (storageDao.get(user.getLogin()) != null) {
            throw new RegistrationException("This login already exists.");
        }
        return storageDao.add(user);
    }
}
