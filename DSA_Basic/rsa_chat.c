#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <openssl/rsa.h>
#include <openssl/pem.h>
#include <openssl/err.h>

// Generate RSA key pair
RSA* generate_keypair(int bits) {
    RSA *rsa = RSA_new();
    BIGNUM *bn = BN_new();
    BN_set_word(bn, RSA_F4);
    RSA_generate_key_ex(rsa, bits, bn, NULL);
    BN_free(bn);
    return rsa;
}

// Encrypt with public key
int rsa_encrypt(RSA *rsa, unsigned char *msg, int msg_len,
                unsigned char *encrypted) {
    return RSA_public_encrypt(msg_len, msg, encrypted, rsa, RSA_PKCS1_OAEP_PADDING);
}

// Decrypt with private key
int rsa_decrypt(RSA *rsa, unsigned char *enc_msg, int enc_len,
                unsigned char *decrypted) {
    return RSA_private_decrypt(enc_len, enc_msg, decrypted, rsa, RSA_PKCS1_OAEP_PADDING);
}

int main() {
    // Step 1: Generate RSA keys for User B (Receiver)
    RSA *rsa_keypair = generate_keypair(2048);

    // Step 2: Message from User A
    unsigned char message[] = "Hello User B! Secure message using RSA.";
    printf("Original Message: %s\n", message);

    // Buffers
    unsigned char encrypted[256];
    unsigned char decrypted[256];

    // Step 3: Encrypt message with User B's Public Key
    int encrypted_len = rsa_encrypt(rsa_keypair, message, strlen((char*)message), encrypted);
    if (encrypted_len == -1) {
        ERR_load_crypto_strings();
        char *err = malloc(130);
        ERR_error_string(ERR_get_error(), err);
        fprintf(stderr, "Encryption Error: %s\n", err);
        free(err);
        return 1;
    }
    printf("Message Encrypted Successfully.\n");

    // Step 4: Decrypt message with User B's Private Key
    int decrypted_len = rsa_decrypt(rsa_keypair, encrypted, encrypted_len, decrypted);
    if (decrypted_len == -1) {
        ERR_load_crypto_strings();
        char *err = malloc(130);
        ERR_error_string(ERR_get_error(), err);
        fprintf(stderr, "Decryption Error: %s\n", err);
        free(err);
        return 1;
    }
    decrypted[decrypted_len] = '\0';

    printf("Decrypted Message: %s\n", decrypted);

    RSA_free(rsa_keypair);
    return 0;
}
