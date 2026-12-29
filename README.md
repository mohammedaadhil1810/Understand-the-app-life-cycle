# Lesson 13: Understand the app life cycle

## What I did
I wrote a small Java program that logs the lifecycle states of an app (CREATED, STARTED, RESUMED, PAUSED, STOPPED, DESTROYED) and explains when each one happens.

## How to run
Requires Java 11 or newer.
```
java Main.java
```

## Output
The output is saved in `output.txt`. It simulates a user opening the app, switching away, coming back, and closing it.

## When each state happens
- **Resumed:** the app is in the foreground and the user can interact with it.
- **Paused:** the app is partly visible or losing focus, for example when a dialog opens or the user switches apps.
- **Stopped:** the app is no longer visible, for example after the user goes to the home screen.
- **Created / Started / Destroyed:** the app is created, becomes visible, or is removed from memory.

## What I learned
Apps move through these states as the user uses them. Code that saves data or stops video should run when the app is paused or stopped, not only when it is closed.

## Notes
This program simulates the lifecycle sequence. It does not run on a real Android device.

## Problems I faced
(Describe any errors you hit and how you fixed them.)
