package com.klu.spv.crypto;

public class XorCipher implements Cipher {

    @Override
    public String encrypt(String plain, String salt) {
        return xor(plain, salt);
    }

    @Override
    public String decrypt(String cipher, String salt) {
        // XOR is reversible using the same function
        return xor(cipher, salt);
    }

    private String xor(String input, String salt) {
        char[] out = new char[input.length()];

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            char k = salt.charAt(i % salt.length()); // modular arithmetic
            out[i] = (char) (c ^ k); // XOR operation
        }

        return new String(out);
    }
}