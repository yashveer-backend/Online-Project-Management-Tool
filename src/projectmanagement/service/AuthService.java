
package projectmanagement.service;

import projectmanagement.model.User;
import projectmanagement.util.PasswordUtil;

public class AuthService {

    private final UserDBService userDBService = new UserDBService();

    public User login(String email, String password) {

        User user = userDBService.getUserByEmail(email);

        if (user == null) {
            return null;
        }

        String storedPassword = user.getPassword();
        if (storedPassword == null) {
            return null;
        }
        // Already hashed password
        if (storedPassword.startsWith("PBKDF2$")) {

            if (PasswordUtil.verifyPassword(password, storedPassword)) {
                return user;
            }

            return null;
        }

        // Migrate an existing plain-text password after successful login
        if (password.equals(storedPassword)) {

            String hashedPassword =
                    PasswordUtil.hashPassword(password);

            boolean updated = userDBService.updatePassword(
                    user.getUserId(), hashedPassword
            );

            if (!updated) {
                return null;
            }

            return new User(
                    user.getUserId(),
                    user.getName(),
                    user.getEmail(),
                    hashedPassword,
                    user.getRole()
            );
        }

        return null;
    }
}
