package com.klu.spv.crypto;

public interface Cipher {

    // Encrypt plain text using a salt/key
    String encrypt(String plain, String salt);

    // Decrypt cipher text using the same salt/key
    String decrypt(String cipher, String salt);
}