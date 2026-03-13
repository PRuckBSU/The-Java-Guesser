Program: Guesser
Language: Java
Java Version: OpenJDK 11

Overview
This program allows the user to play two number guessing games.

1) Human Guesser
The computer generates a random number between 1 and 100 using the
Math.random() method. The user repeatedly guesses the number until
the correct value is entered. The program reports whether the guess
is too high or too low.

2) Computer Guesser
The user thinks of a number between 1 and 100 and the computer guesses it.
The computer uses a binary search algorithm to narrow the possible range
of numbers until the correct answer is found.

Algorithms

Menu
Display the menu options
0) Exit
1) Human Guesser
2) Computer Guesser

Read user choice
If 1 → run humanGuesser
If 2 → run computerGuesser
If 0 → exit program

Human Guesser Algorithm
Generate random number between 1 and 100
Set guess counter to 1

Loop until correct guess
    Ask user for guess
    If guess is lower than number
        print "too low"
    If guess is higher than number
        print "too high"
    If guess equals number
        print success message
    increment counter

Computer Guesser Algorithm
Set low = 1
Set high = 100

Loop until correct
    guess = (low + high) / 2
    ask user if guess is high, low, or correct

    if high
        set high = guess - 1
    if low
        set low = guess + 1
    if correct
        exit loop

Java Documentation Used

Scanner class
https://devdocs.io/openjdk~11/java.base/java/util/scanner

Math.random()
https://devdocs.io/openjdk~11/java.base/java/lang/math

String class
https://devdocs.io/openjdk~11/java.base/java/lang/string
