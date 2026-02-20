# Ciphers

# Overview
This project implements a collection of classical substitution ciphers, demonstrating foundational cryptographic principles and object-oriented design. 
The repository includes:
- Caesar Cipher
- Monoalphabetic Substitution Cipher
- Vigenere Cipher

# Implemented Ciphers

# 1. Caesar Cipher

A shift-based substitution cipher where each letter in the plaintext is shifted by a fixed number of positions in the alphabet.

Example (shift = 3):

Plaintext:  HELLO  
Ciphertext: KHOOR  

Key Characteristics:
- Simple rotational shift
- Vulnerable to brute-force and frequency analysis

# 2. Monoalphabetic Substitution Cipher

A character-by-character substitution cipher where each letter of the alphabet is mapped to a unique substitute letter.

Example:

Plaintext Alphabet:  ABCDEFGHIJKLMNOPQRSTUVWXYZ  
Cipher Alphabet:    QWERTYUIOPASDFGHJKLZXCVBNM  

Key Characteristics:
- Fixed substitution mapping
- More complex than Caesar but still vulnerable to frequency analysis

# 3. Vigenere Cipher

A polyalphabetic substitution cipher that uses a repeating keyword to determine shifting values for each letter.

Example (key = KEY):

Plaintext:  HELLO  
Ciphertext: RIJVS  

Key Characteristics:
- Multiple shifting values
- Harder to break than simple substitution

# Implementation Details

- Language: Java 
- Object-oriented design
- Input validation and case handling
- Encryption and decryption functionality for each cipher

# What This Project Demonstrates

- Understanding of substitution-based encryption
- Implementation of classical cryptographic algorithms
- Structured object-oriented design
