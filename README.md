# RSA

A small Java console program for learning RSA. Bob enters a message, Eva sees
the encrypted message as Base64 text, and Alice receives the decrypted text.

## Run

Install JDK 17 or newer, then run:

```sh
./run.sh
```

Enter a message when prompted. Longer messages, Danish letters and emoji are
supported through UTF-8 encoding.

You can also build an executable jar with Maven:

```sh
mvn clean package
java -jar target/rsa.jar
```

In IntelliJ, open this folder as a Maven project and run `RSA.Main`.

## How it works

The implementation is in `src/main/java/RSA/Main.java`:

1. Choose two primes, calculate `n` and Euler's totient, then find `e` and `d`.
2. Convert the message to UTF-8 bytes and encrypt each byte separately.
3. Store the encrypted numbers as bytes and display them using Base64.
4. Decrypt the number array and decode the recovered bytes as UTF-8 text.

Each message byte is a number from 0 to 255, so every block fits inside the
current modulus. The message's length determines the number of blocks.

This is an educational example using small integer keys and textbook RSA
without secure padding. It is not suitable for protecting real secrets.
