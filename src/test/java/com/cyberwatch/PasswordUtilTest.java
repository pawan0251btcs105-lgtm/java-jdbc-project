package com.cyberwatch;

import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PasswordUtilTest {
    @Test
    public void generatedHashVerifiesOriginalAndRejectsIncorrectPassword() throws Exception {
        String originalPassword = "correct-horse-battery-staple";
        String storedHash = PasswordUtil.hashPassword(originalPassword);

        assertTrue(PasswordUtil.verifyPassword(originalPassword, storedHash));
        assertFalse(PasswordUtil.verifyPassword("incorrect-password", storedHash));
    }
}
