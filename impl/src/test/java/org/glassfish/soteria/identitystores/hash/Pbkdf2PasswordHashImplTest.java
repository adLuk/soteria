/*
 * Copyright (c) 2015, 2020 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package org.glassfish.soteria.identitystores.hash;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 */

public class Pbkdf2PasswordHashImplTest {

    private Pbkdf2PasswordHashImpl hashImpl = new Pbkdf2PasswordHashImpl();

    private static byte[] salt1;
    private static byte[] salt2;

    private static byte[] encodedHash1;
    private static byte[] encodedHash2;
    private static byte[] encodedHash3;
    private static byte[] encodedHash4;

    @BeforeAll
    public static void setup() {
        SecureRandom secureRandom = new SecureRandom();

        salt1 = new byte[32];
        secureRandom.nextBytes(salt1);

        salt2 = new byte[64];
        secureRandom.nextBytes(salt2);

        encodedHash1 = createHash("Soteria".toCharArray(), salt1, "PBKDF2WithHmacSHA256", 16, 32);
        encodedHash2 = createHash("Soteria".toCharArray(), salt2, "PBKDF2WithHmacSHA512", 1024, 64);
        encodedHash3 = createHash("SomethingElse".toCharArray(), salt1, "PBKDF2WithHmacSHA512", 1024, 64);
        encodedHash4 = createHash("SomethingElse".toCharArray(), salt2, "PBKDF2WithHmacSHA256", 32, 32);
    }

    @Test
    public void verify() {
        // Some happy cases
        assertTrue(hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA256", 16)));
        assertTrue(hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash2, salt2, "PBKDF2WithHmacSHA512", 1024)));
        assertTrue(hashImpl.verify("SomethingElse".toCharArray(), encodedPassword(encodedHash3, salt1, "PBKDF2WithHmacSHA512", 1024)));
        assertTrue(hashImpl.verify("SomethingElse".toCharArray(), encodedPassword(encodedHash4, salt2, "PBKDF2WithHmacSHA256", 32)));
    }

    @Test
    public void verify_failure() {
        // Some wrong  cases
        assertFalse(hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA256", 64)));
        assertFalse(hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA512", 16)));
        assertFalse(hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash1, salt2, "PBKDF2WithHmacSHA256", 16)));
        assertFalse(hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash2, salt1, "PBKDF2WithHmacSHA256", 16)));

        assertFalse(hashImpl.verify("SomethingElse".toCharArray(), encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA256", 16)));
    }

    @Test
    public void verify_wrong1() {
        // Not supported algo
        assertThrows(IllegalArgumentException.class, () -> hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA1", 64)));
    }

    @Test
    public void verify_wrong2() {
        // iterations not a number
        String encodedPassword = encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA256", 12);
        String newValue = encodedPassword.replaceAll(":12:", ":hihihi:");
        assertThrows(IllegalArgumentException.class, () -> hashImpl.verify("Soteria".toCharArray(), newValue));
    }

    @Test
    public void verify_wrong3() {
        // since -1 (or illegal value) is not captured within Soteria ....
        assertThrows(IllegalArgumentException.class, () -> hashImpl.verify("Soteria".toCharArray(), encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA256", -1)));
    }

    @Test
    public void verify_wrong4() {
        // Illegal Base64
        String encodedPassword = encodedPassword(encodedHash1, salt1, "PBKDF2WithHmacSHA256", 64);
        String newValue = encodedPassword.substring(0, 30) + "$" + encodedPassword.substring(31); // add an illegal value
        assertThrows(IllegalArgumentException.class, () -> hashImpl.verify("Soteria".toCharArray(), newValue));
    }

    private String encodedPassword(byte[] encodedHash, byte[] salt, String algo, int iterations) {
        return algo + ":" + iterations + ":" + Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(encodedHash);
    }

    private static byte[] createHash(char[] password, byte[] salt, String algorithm, int iterations, int keySizeBytes) {
        // We don't use the Pbkdf2PasswordHashImpl code itself as we absolutely want to be sure that we are testing independently.

        try {
            return SecretKeyFactory.getInstance(algorithm).generateSecret(
                    new PBEKeySpec(password, salt, iterations, keySizeBytes * 8)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException(e);
        }
    }

}
