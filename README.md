# Assignment 2 — Playlist

## 1. What the program does
This project implements the core of a music application in Java using encapsulation and object relationships. It includes an immutable `Artist` class, a `Song` class that tracks plays and likes with strict validation, and a `Playlist` class backed by a fixed-size array. Bad input never crashes the program; invalid values fall back to safe defaults such as `"Unknown artist"`, `"Untitled"`, or `0`. A single `Song` object can be shared across multiple playlists while keeping a single source of truth for its play and like counts.

![UML Class Diagram](docs/classes.png)

## 2. How to compile and run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests.

## 3. Design answers
Why may getArtist() return the object itself, while getSongs() must return a new array?

Artist is immutable (all fields are private final and there are no setters), so returning the reference directly cannot corrupt its state. In contrast, a Java array (Song[]) is mutable: if getSongs() returned the internal array, external code could overwrite elements (e.g., set an item to null) and break Playlist encapsulation.

Why is the link between Playlist and Song an aggregation?

A song exists independently of any playlist and can belong to several playlists at the same time. Removing a song from a playlist or discarding the playlist does not destroy the Song object.

One bug I met and how I fixed it:

In Song.likeRate(), integer division likes / plays would always evaluate to 0 when likes < plays. I fixed it by casting likes to double: (double) likes / plays.

## 4. AI use
I used Gemini for assignment planning, code review (fixing validation and method signatures in Artist and Song), and drafting Playlist, Main, LabTests, and README.md. AI code completion in the IDE is turned off.
